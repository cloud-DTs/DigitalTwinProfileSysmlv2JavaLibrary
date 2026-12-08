package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.AbstractType;
import Model.Slots;
import lombok.Getter;
import org.example.Model.Component.ComponentTopicUsage;
import org.omg.sysml.lang.sysml.Type;

// slots of DigitalTwinLibrary::LibComponentFeedback
public class ComponentFeedBackCore extends FeedBackCore {
	public ComponentFeedBackCore(Type sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Getter private ComponentTopicUsage componentTopic;

	@Override
	protected void fillTarget(AbstractType<?, ?> owner) {
		componentTopic = Slots.exactlyOne(owner, "componentTopic", slot(mapper.mapSlot("componentTopic", owner, ComponentTopicUsage.class)));
	}
}
