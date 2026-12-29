package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.AbstractType;
import Model.Slots;
import lombok.Getter;
import org.example.Model.Attribute.TwinAttributeStringUsage;
import org.omg.sysml.lang.sysml.Type;

// slots of DigitalTwinLibrary::LibExternalFeedback
public class ExternalFeedBackCore extends FeedBackCore {
	public ExternalFeedBackCore(Type sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Override
	protected boolean isTargetEmpty() {
		return externalTopic == null || externalTopic.getExpression().isEmpty() || externalTopic.getExpression().get().getValue() == null || externalTopic.getExpression().get().getValue().isEmpty();
	}

	@Getter private TwinAttributeStringUsage externalTopic;

	@Override
	protected void fillTarget(AbstractType<?, ?> owner) {
		externalTopic = Slots.exactlyOne(owner, "externalTopic", slot(mapper.mapSlot("externalTopic", owner, TwinAttributeStringUsage.class)));
	}
}
