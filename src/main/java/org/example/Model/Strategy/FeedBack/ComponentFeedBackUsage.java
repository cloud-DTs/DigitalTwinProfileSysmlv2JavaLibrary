package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.omg.sysml.lang.sysml.Feature;

// feedback of kind component: result is sent to the device of a component
@MappedLibrary(libraryName = "DigitalTwinLibrary::LibComponentFeedback", core = ComponentFeedBackCore.class)
public class ComponentFeedBackUsage extends FeedBackUsage<ComponentFeedBackCore, ComponentFeedBackDefinition> implements ComponentFeedBackCoreApi {
	public ComponentFeedBackUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
