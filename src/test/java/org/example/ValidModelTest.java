package org.example;

import Main.ResultConverter;
import org.example.Model.Attribute.InputParameterUsage;
import org.example.Model.Attribute.MeasureAttributeUsage;
import org.example.Model.Component.ComponentUsage;
import org.example.Model.Condition.ConditionUsage;
import org.example.Model.Entity.EntityUsage;
import org.example.Model.Expression.TwinLiteralStringUsage;
import org.example.Model.Strategy.FeedBack.AttributeFeedBackUsage;
import org.example.Model.Strategy.FeedBack.ComponentFeedBackUsage;
import org.example.Model.Strategy.FeedBack.ExternalFeedBackUsage;
import org.example.Model.Strategy.StrategyActionUsage;
import org.example.Model.Twin.TwinDefinition;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ValidModelTest extends AbstractDTLibraryTest {

	private TwinDefinition twin(ResultConverter result) {
		List<TwinDefinition> twins = result.getByType(TwinDefinition.class).stream().filter(t -> !t.isLibrary()).toList();
		assertEquals(1, twins.size());
		return twins.getFirst();
	}

	private StrategyActionUsage action(TwinDefinition twin) {
		return twin.getConditions().getFirst().getStrategyActions().getFirst();
	}

	private EntityUsage entity(TwinDefinition twin, String name) {
		return twin.getEntities().stream().filter(e -> name.equals(e.getName())).findFirst().orElseThrow();
	}

	@Test
	public void entitiesAndComponents() throws Exception {
		TwinDefinition twin = twin(parse("valid"));
		assertEquals(List.of("battery", "KebaP30", "SieVersicharge", "SieChargeCC", "pv", "SieChargeD", "SieCPC20"),
				twin.getEntities().stream().map(EntityUsage::getName).toList());

		EntityUsage keba = entity(twin, "KebaP30");
		assertEquals(List.of("p13"), keba.getComponents().stream().map(ComponentUsage::getName).toList());
		assertEquals(List.of("maxConsumption"), keba.getConstAttributes().stream().map(c -> c.getName()).toList());
		assertEquals(List.of("power"), keba.getComponents().getFirst().getMeasurements().stream().map(MeasureAttributeUsage::getName).toList());
	}

	@Test
	public void conditionReferencesResolveToMappedInstances() throws Exception {
		TwinDefinition twin = twin(parse("valid"));
		EntityUsage keba = entity(twin, "KebaP30");
		ComponentUsage p13 = keba.getComponents().getFirst();
		MeasureAttributeUsage<?, ?> power = p13.getMeasurements().getFirst();

		ConditionUsage condition = twin.getConditions().getFirst();
		assertEquals(power.getId(), condition.getLeftOperand().orElseThrow().getReference().orElseThrow().getId());
		assertEquals(keba.getConstAttributes().getFirst().getId(), condition.getRightOperand().orElseThrow().getReference().orElseThrow().getId());

		StrategyActionUsage action = condition.getStrategyActions().getFirst();
		ComponentFeedBackUsage feedback = assertInstanceOf(ComponentFeedBackUsage.class, action.getFeedback().orElseThrow());
		assertEquals(p13.getId(), feedback.getComponentTopic().getReference().orElseThrow().getId());
		assertEquals(2, action.getInputParameters().size());
		for (InputParameterUsage input : action.getInputParameters()) {
			assertEquals(power.getId(), input.getReference().orElseThrow().getId());
		}
	}

	@Test
	public void requiredStrategyActionSlots() throws Exception {
		StrategyActionUsage action = twin(parse("valid")).getConditions().getFirst().getStrategyActions().getFirst();
		assertNotNull(action.getActionName());
		assertNotNull(action.getPathToCode());
		assertNotNull(action.getExternal());
		assertEquals("LAMBDA", action.getStrategyType().getValue().orElseThrow().name());
		assertInstanceOf(ComponentFeedBackUsage.class, action.getFeedback().orElseThrow());
	}

	@Test
	public void outputParametersReferenceMeasurements() throws Exception {
		TwinDefinition twin = twin(parse("valid"));
		EntityUsage keba = entity(twin, "KebaP30");
		StrategyActionUsage action = twin.getConditions().getFirst().getStrategyActions().getFirst();
		assertEquals(List.of(keba.getComponents().getFirst().getMeasurements().getFirst().getId(), keba.getConstAttributes().getFirst().getId()),
				action.getOutputParameters().stream().map(output -> output.getReference().orElseThrow().getId()).toList());
	}

	@Test
	public void externalFeedbackHasTopicAndPayload() throws Exception {
		ExternalFeedBackUsage feedback = assertInstanceOf(ExternalFeedBackUsage.class, action(twin(parse("externalFeedback"))).getFeedback().orElseThrow());
		assertEquals("MGrid/iot-data", feedback.getExternalTopic().getExpression().filter(TwinLiteralStringUsage.class::isInstance)
				.map(TwinLiteralStringUsage.class::cast).map(TwinLiteralStringUsage::getValue).orElseThrow());
		assertTrue(feedback.getCustomPayload().isPresent());
	}

	@Test
	public void attributeFeedbackReferencesMeasurement() throws Exception {
		TwinDefinition twin = twin(parse("attributeFeedback"));
		MeasureAttributeUsage<?, ?> power = entity(twin, "KebaP30").getComponents().getFirst().getMeasurements().getFirst();
		AttributeFeedBackUsage feedback = assertInstanceOf(AttributeFeedBackUsage.class, action(twin).getFeedback().orElseThrow());
		assertEquals(power.getId(), feedback.getAttributeTopic().getReference().orElseThrow().getId());
	}

	@Test
	public void feedbackIsOptional() throws Exception {
		assertTrue(action(twin(parse("noFeedback"))).getFeedback().isEmpty());
	}
}
