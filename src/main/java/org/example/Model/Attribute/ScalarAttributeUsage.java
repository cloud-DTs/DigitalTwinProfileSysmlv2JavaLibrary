package org.example.Model.Attribute;

import Mapper.Mapper;
import Model.Predefined.MetaClasses.Expression.LiteralUsage;
import Model.Slots;
import lombok.Getter;
import org.omg.sysml.lang.sysml.Expression;
import org.omg.sysml.lang.sysml.Feature;

import java.util.Optional;

public abstract class ScalarAttributeUsage<C extends TwinAttributeCore, D extends TwinAttributeDefinition<?>>
		extends TwinAttributeUsage<C, D> {

	private static final Class<LiteralUsage<?>> LITERAL = Slots.rawClassOf(LiteralUsage.class);

	@Getter private Optional<? extends LiteralUsage<?>> expression = Optional.empty();

	protected ScalarAttributeUsage(Feature sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Override
	public void fillSlots() {
		super.fillSlots();
		expression = instance.mapOwnedElement(Expression.class, this, getExpressionClass()).stream().findFirst();
	}

	public Class<? extends LiteralUsage<?>> getExpressionClass() {
		return LITERAL;
	}
}