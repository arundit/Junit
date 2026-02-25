package com.JunitDemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {

	@Test

	void test() {

		Calculator calc = new Calculator();

		assertEquals(5, calc.add(2, 3), "Addition should return sum of numbers");

	}

	@Test

	void testAssertEquals() {

		Calculator calc = new Calculator();

		assertEquals(8, calc.add(4, 5), "Sum should be 9");

	}

	@Test

	void testAssertNotEquals() {

		Calculator calc = new Calculator();

		assertNotEquals(9, calc.add(4, 5), "Sum should not be 8");

	}

}
