package org.example;

import org.example.Model.Entity.EntityUsage;
import org.example.Model.Twin.TwinDefinition;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class ModelChecksTest extends AbstractDTLibraryTest {

	private void assertFails(String model, String... fragments) {
		Exception exception = assertThrows(IllegalArgumentException.class, () -> parse(model));
		for (String fragment : fragments) {
			assertTrue(exception.getMessage().contains(fragment), exception.getMessage());
		}
	}

	// ---- valid model still passes --------------------------------------------

	@Test
	public void validModelPasses() {
		assertDoesNotThrow(() -> parse("valid"));
	}

	@Test
	public void redefinitionWithoutOwnNameTakesRedefinedName() throws Exception {
		// valid model: KebaP30 contains ':>>maxConsumption { ... }' without an own name
		TwinDefinition twin = parse("valid").getByType(TwinDefinition.class).stream()
				.filter(t -> !t.isLibrary()).findFirst().orElseThrow();
		EntityUsage keba = twin.getEntities().stream()
				.filter(e -> "KebaP30".equals(e.getName())).findFirst().orElseThrow();
		assertEquals(List.of("maxConsumption"),
				keba.getConstAttributes().stream().map(c -> c.getName()).toList());
	}

	// ---- name rule (covers checks 1 and 5) -----------------------------------

	@Test
	public void measureAttributeNeedsName() {
		// check 1: '#measureAttribute { ... }' without a name in KebaP30.p13
		assertFails("unnamedMeasureAttribute", "has no name");
	}

	@Test
	public void subsettingWithoutNameIsRejected() {
		// ':>maxConsumption { ... }' introduces a new feature without a name
		assertFails("unnamedSubsetting", "has no name");
	}

	@Test
	public void inputParameterNeedsName() {
		// check 5: ':> inputParameters = ...' without an own name
		assertFails("unnamedInputParameter", "has no name");
	}

	// ---- conditions ------------------------------------------------------------

	@Test
	public void conditionNeedsStrategyAction() {
		// check 2
		assertFails("conditionWithoutStrategyAction", "noAction", "has no strategy actions");
	}

	// ---- feedback (checks 3 and 4 are covered in InvalidModelTest:
	//      feedbackNeedsItsTarget, feedbackTakesOnlyItsOwnTarget) --------------

	@Test
	public void customPayloadMustBeJson() {
		// check 6
		assertFails("customPayloadNoJson", "customPayload", "no valid JSON");
	}

	// ---- constant values -------------------------------------------------------

	@Test
	public void constValueMustMatchDataType() {
		// check 7: "abc" for a DOUBLE constant
		assertFails("constValueNoNumber", "maxConsumption", "is no DOUBLE");
	}

	@Test
	public void vectorValueNeedsBrackets() {
		// check 7: "15.0, 1.0" for a VECTOR_DOUBLE constant
		assertFails("vectorWithoutBrackets", "maxConsumption", "is no VECTOR_DOUBLE");
	}

	// ---- twin ------------------------------------------------------------------

	@Test
	public void twinNameAtMostTenCharacters() {
		// check 8: 'MGridTooLongName' has 16 characters
		assertFails("twinNameTooLong", "MGridTooLongName", "longer than 10");
	}
}
