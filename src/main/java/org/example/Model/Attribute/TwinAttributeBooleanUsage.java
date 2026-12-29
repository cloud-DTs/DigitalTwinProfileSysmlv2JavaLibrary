package org.example.Model.Attribute;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.example.Model.Expression.TwinLiteralBooleanUsage;
import org.example.Model.Expression.TwinLiteralIntegerUsage;
import org.omg.sysml.lang.sysml.Feature;

import java.util.Optional;

@MappedLibrary(libraryName = "ScalarValues::Boolean", core = TwinAttributeCore.class)
public class TwinAttributeBooleanUsage extends ScalarAttributeUsage<TwinAttributeCore, TwinAttributeBooleanDefinition> {
	public TwinAttributeBooleanUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}
	@Override
	public Optional<TwinLiteralBooleanUsage> getExpression() {
		return (Optional<TwinLiteralBooleanUsage>) super.getExpression();
	}

	@Override
	public Class<TwinLiteralBooleanUsage> getExpressionClass() {
		return TwinLiteralBooleanUsage.class;
	}
}
