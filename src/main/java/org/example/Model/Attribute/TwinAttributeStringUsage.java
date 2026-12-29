package org.example.Model.Attribute;

import Mapper.Mapper;
import Model.Annotation.MappedLibrary;
import Model.Predefined.MetaClasses.Expression.LiteralStringUsage;
import Model.Predefined.MetaClasses.Expression.LiteralUsage;
import Model.Slots;
import org.example.Model.Expression.TwinLiteralStringUsage;
import org.omg.sysml.lang.sysml.Expression;
import org.omg.sysml.lang.sysml.Feature;

import java.util.Optional;

@MappedLibrary(libraryName = "ScalarValues::String", core = TwinAttributeCore.class)
public class TwinAttributeStringUsage extends ScalarAttributeUsage<TwinAttributeCore, TwinAttributeStringDefinition> {
	public TwinAttributeStringUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}


	@Override
	public Optional<TwinLiteralStringUsage> getExpression() {
		return (Optional<TwinLiteralStringUsage>) super.getExpression();
	}

	@Override
	public Class<TwinLiteralStringUsage> getExpressionClass() {
		return TwinLiteralStringUsage.class;
	}
}
