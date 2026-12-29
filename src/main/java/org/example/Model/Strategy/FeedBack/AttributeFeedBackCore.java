package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.AbstractType;
import Model.Slots;
import lombok.Getter;
import org.example.Model.Attribute.AttributeTopicUsage;
import org.omg.sysml.lang.sysml.Type;

// slots of DigitalTwinLibrary::LibAttributeFeedback
public class AttributeFeedBackCore extends FeedBackCore {
	public AttributeFeedBackCore(Type sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Override
	protected boolean isTargetEmpty() {
		return attributeTopic == null || attributeTopic.getReference().isEmpty();
	}

	@Getter private AttributeTopicUsage attributeTopic;

	@Override
	protected void fillTarget(AbstractType<?, ?> owner) {
		attributeTopic = Slots.exactlyOne(owner, "attributeTopic", slot(mapper.mapSlot("attributeTopic", owner, AttributeTopicUsage.class)));
	}
}
