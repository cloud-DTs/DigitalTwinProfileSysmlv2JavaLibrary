package org.example.Model.Condition;

import Mapper.Mapper;
import Model.AbstractType;
import Model.Annotation.MappedLibrary;
import Model.Slots;
import Model.Usage;
import org.example.Model.Attribute.LeftOperandUsage;
import org.example.Model.Attribute.RightOperandUsage;
import org.example.Model.Enums.EnumComparisonOperatorUsage;
import org.example.Model.Strategy.StrategyActionUsage;
import org.omg.sysml.lang.sysml.Feature;

import java.util.List;

@MappedLibrary(libraryName = "DigitalTwinLibrary::LibTwinConditionAction", core = ConditionCore.class)
public class ConditionUsage extends Usage<ConditionCore, Feature, ConditionDefinition> implements ConditionCoreApi {

	public ConditionUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Override
	public void fillSlots() {
		super.fillSlots();
		if (getStrategyActions().isEmpty())
			throw new IllegalArgumentException("Condition '%s' has no strategy actions".formatted(getName()));
		if (getLeftOperand().isEmpty() || getRightOperand().isEmpty())
			throw new IllegalArgumentException("Condition '%s' needs a leftOperand and a rightOperand".formatted(getName()));
	}
}
