package org.example.Model.Strategy.FeedBack;

import Mapper.Mapper;
import Model.Usage;
import org.omg.sysml.lang.sysml.Feature;

// common base of the feedback usages, the concrete kind decides the target
public abstract class FeedBackUsage<C extends FeedBackCore, D extends FeedBackDefinition<C>> extends Usage<C, Feature, D> implements FeedBackCoreApi<C> {
	protected FeedBackUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
}
