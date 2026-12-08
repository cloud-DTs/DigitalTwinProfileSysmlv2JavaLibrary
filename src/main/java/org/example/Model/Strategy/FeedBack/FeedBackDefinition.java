package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Definition;
import org.omg.sysml.lang.sysml.Classifier;

// DigitalTwinLibrary::LibFeedback is abstract, only its subclasses are mapped
public abstract class FeedBackDefinition<C extends FeedBackCore> extends Definition<C, Classifier> implements FeedBackCoreApi<C> {
	protected FeedBackDefinition(Classifier sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
