package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.omg.sysml.lang.sysml.Classifier;

@MappedLibrary(libraryName = "DigitalTwinLibrary::LibExternalFeedback", core = ExternalFeedBackCore.class)
public class ExternalFeedBackDefinition extends FeedBackDefinition<ExternalFeedBackCore> implements ExternalFeedBackCoreApi {
	public ExternalFeedBackDefinition(Classifier sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
