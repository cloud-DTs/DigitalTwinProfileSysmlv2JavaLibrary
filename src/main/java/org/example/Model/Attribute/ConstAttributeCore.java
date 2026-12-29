package org.example.Model.Attribute;

import Mapper.Mapper;
import Model.AbstractType;
import Model.Slots;
import lombok.Getter;
import org.example.Model.Enums.EnumAttributeDataType;
import org.example.Model.Enums.EnumAttributeUsage;
import org.example.Model.Expression.TwinLiteralStringUsage;
import org.omg.sysml.lang.sysml.DataType;
import org.omg.sysml.lang.sysml.Feature;
import org.omg.sysml.lang.sysml.Type;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

// slots of DigitalTwinLibrary::ConstAttributes, which specializes LibDTAttributes
public class ConstAttributeCore extends MeasureAttributeCore {

	private static final String INTEGER = "[+-]?\\d+";
	private static final String DOUBLE = "[+-]?(\\d+(\\.\\d*)?|\\.\\d+)([eE][+-]?\\d+)?";
	private static final String TEXT = "[^,\\[\\]()]*";

	private static final Map<EnumAttributeDataType, Pattern> PATTERNS = new EnumMap<>(Map.of(
			EnumAttributeDataType.STRING, Pattern.compile(".*", Pattern.DOTALL),
			EnumAttributeDataType.INTEGER, Pattern.compile(INTEGER),
			EnumAttributeDataType.DOUBLE, Pattern.compile(DOUBLE),
			EnumAttributeDataType.VECTOR_INTEGER, Pattern.compile(vector(INTEGER)),
			EnumAttributeDataType.VECTOR_DOUBLE, Pattern.compile(vector(DOUBLE)),
			EnumAttributeDataType.VECTOR_STRING, Pattern.compile(vector(TEXT))));

	@Getter private Optional<TwinAttributeStringUsage> value = Optional.empty();

	public ConstAttributeCore(Type sysmlElement, Mapper mapper) {
		super(sysmlElement, mapper);
	}

	@Override
	protected void fillDTSlots(AbstractType<?, ?> owner, List<Feature> features) {
		super.fillDTSlots(owner, features);
		value = Slots.atMostOne(owner, "value", slot(mapper.mapSlot("value", owner, TwinAttributeStringUsage.class)));
		checkValueMatchesDataType(owner);
	}

	private void checkValueMatchesDataType(AbstractType<?, ?> owner) {
		if (value.isEmpty()) return;

		if(value.get().getExpression().isEmpty()){
			return;
		}

		TwinLiteralStringUsage literal = value.get().getExpression().get();
		String raw = literal.getValue();
		EnumAttributeDataType type = getDataType().flatMap(EnumAttributeUsage::getValue).orElse(EnumAttributeDataType.STRING);
		if (raw == null || !getRegex(type).matcher(raw.trim()).matches()) {
			throw new IllegalArgumentException("Const attribute '%s': value '%s' is no %s"
					.formatted(owner.getName(), raw, type));
		}
	}

	static Pattern getRegex(EnumAttributeDataType dataType) {
		Pattern pattern = PATTERNS.get(dataType);
		if (pattern == null) throw new IllegalArgumentException("No value pattern for data type " + dataType);
		return pattern;
	}

	private static String vector(String element) {
		String body = "\\s*(" + element + "(\\s*,\\s*" + element + ")*)?\\s*";
		return "\\[" + body + "\\]|\\(" + body + "\\)";
	}
}
