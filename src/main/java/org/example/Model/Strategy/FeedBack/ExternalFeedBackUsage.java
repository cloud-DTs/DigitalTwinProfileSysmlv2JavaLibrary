package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.omg.sysml.lang.sysml.Feature;

// feedback of kind external: result is sent to a given MQTT topic
@MappedLibrary(libraryName = "DigitalTwinLibrary::LibExternalFeedback", core = ExternalFeedBackCore.class)
public class ExternalFeedBackUsage extends FeedBackUsage<ExternalFeedBackCore, ExternalFeedBackDefinition> implements ExternalFeedBackCoreApi {
	public ExternalFeedBackUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
