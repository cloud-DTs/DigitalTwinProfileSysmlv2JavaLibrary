package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.omg.sysml.lang.sysml.Classifier;

@MappedLibrary(libraryName = "DigitalTwinLibrary::LibAttributeFeedback", core = AttributeFeedBackCore.class)
public class AttributeFeedBackDefinition extends FeedBackDefinition<AttributeFeedBackCore> implements AttributeFeedBackCoreApi {
	public AttributeFeedBackDefinition(Classifier sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
