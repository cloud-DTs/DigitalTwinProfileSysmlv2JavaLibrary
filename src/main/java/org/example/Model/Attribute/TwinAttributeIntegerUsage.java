package org.example.Model.Attribute;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import org.example.Model.Expression.TwinLiteralIntegerUsage;
import org.example.Model.Expression.TwinLiteralStringUsage;
import org.omg.sysml.lang.sysml.Feature;

import java.util.Optional;

@MappedLibrary(libraryName = "ScalarValues::Integer", core = TwinAttributeCore.class)
public class TwinAttributeIntegerUsage extends ScalarAttributeUsage<TwinAttributeCore, TwinAttributeIntegerDefinition> {
	public TwinAttributeIntegerUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Override
	public Optional<TwinLiteralIntegerUsage> getExpression() {
		return (Optional<TwinLiteralIntegerUsage>) super.getExpression();
	}

	@Override
	public Class<TwinLiteralIntegerUsage> getExpressionClass() {
		return TwinLiteralIntegerUsage.class;
	}
}
