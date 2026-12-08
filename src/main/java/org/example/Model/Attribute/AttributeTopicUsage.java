package org.example.Model.Attribute;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.omg.sysml.lang.sysml.Feature;

@MappedLibrary(libraryName = "DigitalTwinLibrary::attributeTopic",core = MeasureAttributeCore.class)
public class AttributeTopicUsage extends MeasureReferenceUsage {
	public AttributeTopicUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);

	}
}

