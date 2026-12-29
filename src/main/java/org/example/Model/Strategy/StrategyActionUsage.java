package org.example.Model.Strategy;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import Model.Usage;
import org.example.Model.Condition.ConditionUsage;
import org.omg.sysml.lang.sysml.Feature;

@MappedLibrary(libraryName = "DigitalTwinLibrary::LibTwinStrategyAction", core = StrategyActionCore.class)
public class StrategyActionUsage extends Usage<StrategyActionCore, Feature, StrategyActionDefinition> implements StrategyActionCoreApi {
	public StrategyActionUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Override
	public void fillSlots() {
		super.fillSlots();
		if (getParent().filter(ConditionUsage.class::isInstance).isEmpty()) return;
		if (getPathToCode().getExpression().isEmpty())
			throw new IllegalArgumentException("Strategy action '%s': pathToCode has no value".formatted(getName()));
		if (getStrategyType().getValue().isEmpty())
			throw new IllegalArgumentException("Strategy action '%s': strategyType has no value".formatted(getName()));
		}
}
