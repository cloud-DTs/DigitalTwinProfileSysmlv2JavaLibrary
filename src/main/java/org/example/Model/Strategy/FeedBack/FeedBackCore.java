package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.AbstractType;
import Model.Predefined.MetaClasses.Expression.LiteralUsage;
import Model.Slots;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import org.example.Model.Attribute.TwinAttributeStringUsage;
import org.example.Model.DTCore;
import org.omg.sysml.lang.sysml.Feature;
import org.omg.sysml.lang.sysml.Type;

import java.util.List;
import java.util.Optional;

// slots of DigitalTwinLibrary::LibFeedback, shared by all kinds of feedback
public abstract class FeedBackCore extends DTCore {
	protected FeedBackCore(Type sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Getter private Optional<TwinAttributeStringUsage> customPayload = Optional.empty();

	private static final ObjectMapper JSON = new ObjectMapper();

	@Override
	protected void fillDTSlots(AbstractType<?, ?> owner, List<Feature> features) {
		customPayload = Slots.atMostOne(owner, "customPayload", slot(mapper.mapSlot("customPayload", owner, TwinAttributeStringUsage.class)));
		fillTarget(owner);
		if (isTargetEmpty())
			throw new IllegalArgumentException("Feedback '%s': topic is empty".formatted(owner.getName()));
		checkCustomPayloadIsJsonObject(owner);
	}
	protected abstract boolean isTargetEmpty();

	private void checkCustomPayloadIsJsonObject(AbstractType<?, ?> owner) {
		String raw = customPayload.flatMap(TwinAttributeStringUsage::getExpression)
				.map(LiteralUsage::getValue).orElse(null);
		if (raw == null) return;
		try {
			if (!JSON.readTree(raw).isObject()) {
				throw new IllegalArgumentException("Feedback '%s': customPayload '%s' is no valid JSON object"
						.formatted(owner.getName(), raw));
			}
		} catch (JsonProcessingException e) {
			throw new IllegalArgumentException("Feedback '%s': customPayload '%s' is no valid JSON: %s"
					.formatted(owner.getName(), raw, e.getOriginalMessage()), e);
		}
	}


	protected abstract void fillTarget(AbstractType<?, ?> owner);
}
