package org.example.Model.Strategy;

import Model.Core.CoreApi;
import org.example.Model.Attribute.*;
import org.example.Model.Enums.EnumStrategyTypeUsage;
import org.example.Model.Strategy.FeedBack.FeedBackUsage;

import java.util.List;
import java.util.Optional;

public interface StrategyActionCoreApi extends CoreApi<StrategyActionCore> {
	default TwinAttributeStringUsage getActionName() { return getCore().getActionName(); }
	default Optional<TwinAttributeStringUsage> getDescription() { return getCore().getDescription(); }
	default TwinAttributeBooleanUsage getExternal() { return getCore().getExternal(); }
	default TwinAttributeStringUsage getPathToCode() { return getCore().getPathToCode(); }
	default List<InputParameterUsage> getInputParameters() { return getCore().getInputParameters(); }
	default List<OutputParameterUsage> getOutputParameters() { return getCore().getOutputParameters(); }
	default EnumStrategyTypeUsage getStrategyType() { return getCore().getStrategyType(); }
	default Optional<FeedBackUsage> getFeedback() { return getCore().getFeedback(); }
}
