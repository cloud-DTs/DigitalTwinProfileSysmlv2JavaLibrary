package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Checks that a triggered condition is complete, and that a feedback topic is never empty.
 * Each model is a copy of models/valid with exactly one change.
 * Values a definition leaves open may be set in the usage.
 */
public class ConditionChecksTest extends AbstractDTLibraryTest {

	private void assertFails(String model, String... fragments) {
		Exception exception = assertThrows(IllegalArgumentException.class, () -> parse(model));
		for (String fragment : fragments) {
			assertTrue(exception.getMessage().contains(fragment), exception.getMessage());
		}
	}

	// ---- operands ----------------------------------------------------------------

	@Test
	public void conditionNeedsLeftOperand() {
		assertFails("conditionWithoutLeftOperand", "stopCharging", "needs a leftOperand and a rightOperand");
	}

	@Test
	public void conditionNeedsRightOperand() {
		assertFails("conditionWithoutRightOperand", "stopCharging", "needs a leftOperand and a rightOperand");
	}

	@Test
	public void operandsMaySetOnlyInUsage() {
		// valid model: the definition StopCharging has no operands, the usage stopCharging sets both
		assertDoesNotThrow(() -> parse("valid"));
	}

	// ---- pathToCode ----------------------------------------------------------------

	@Test
	public void pathToCodeNeedsValue() {
		// definition writes ':>> pathToCode;' and the usage does not set it
		assertFails("pathToCodeWithoutValue", "pathToCode has no value");
	}

	@Test
	public void pathToCodeMaySetOnlyInUsage() {
		// definition writes ':>> pathToCode;', the usage sets ':>> pathToCode = "";'
		assertDoesNotThrow(() -> parse("pathToCodeSetInUsage"));
	}

	// ---- strategyType --------------------------------------------------------------

	@Test
	public void strategyTypeNeedsValue() {
		// definition writes ':>> strategyType;' and the usage does not set it
		assertFails("strategyTypeWithoutValue", "strategyType has no value");
	}

	@Test
	public void strategyTypeMaySetOnlyInUsage() {
		// definition writes ':>> strategyType;', the usage sets it to LAMBDA
		assertDoesNotThrow(() -> parse("strategyTypeSetInUsage"));
	}

	// ---- feedback topic: never empty -----------------------------------------------

	@Test
	public void externalTopicMustNotBeEmptyString() {
		assertFails("externalTopicEmpty", "topic is empty");
	}

	@Test
	public void externalTopicNeedsValue() {
		assertFails("externalTopicWithoutValue", "topic is empty");
	}

	@Test
	public void componentTopicNeedsReference() {
		assertFails("componentTopicWithoutValue", "topic is empty");
	}

	@Test
	public void attributeTopicNeedsReference() {
		assertFails("attributeTopicWithoutValue", "topic is empty");
	}
}
