package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.omg.sysml.lang.sysml.Feature;

// feedback of kind attribute: result is written into an attribute of the twin
@MappedLibrary(libraryName = "DigitalTwinLibrary::LibAttributeFeedback", core = AttributeFeedBackCore.class)
public class AttributeFeedBackUsage extends FeedBackUsage<AttributeFeedBackCore, AttributeFeedBackDefinition> implements AttributeFeedBackCoreApi {
	public AttributeFeedBackUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
