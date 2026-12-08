package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.AbstractType;
import Model.Slots;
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

	@Override
	protected void fillDTSlots(AbstractType<?, ?> owner, List<Feature> features) {
		customPayload = Slots.atMostOne(owner, "customPayload", slot(mapper.mapSlot("customPayload", owner, TwinAttributeStringUsage.class)));
		fillTarget(owner);
	}


	protected abstract void fillTarget(AbstractType<?, ?> owner);
}
