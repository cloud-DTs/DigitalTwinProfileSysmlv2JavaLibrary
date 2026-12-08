package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.omg.sysml.lang.sysml.Classifier;

@MappedLibrary(libraryName = "DigitalTwinLibrary::LibComponentFeedback", core = ComponentFeedBackCore.class)
public class ComponentFeedBackDefinition extends FeedBackDefinition<ComponentFeedBackCore> implements ComponentFeedBackCoreApi {
	public ComponentFeedBackDefinition(Classifier sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
