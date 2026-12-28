package com.veeva.tests;

import org.testng.annotations.Test;

import java.util.List;

import static com.veeva.constants.CarbohydrateCalculationConstants.*;
import static com.veeva.constants.Constants.*;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for Katch-McArdle formula in the carbohydrate calculator.
* BMR = 370 + (21.6 × lean body mass in kg)
* Activity factor
* Sedentary: little or no exercise = 1.2
* Light: exercise 1-3 times/week = 1.375
* Moderate: exercise 4-5 times/week = 1.465
* Active: daily exercise or intense exercise 3-4 times/week = 1.55
* Very active: intense exercise 6-7 times/week = 1.725
* Extra active: very intense exercise daily, or physical job = 1.9
* Daily calorie needs = BMR × activity factor
 */
public class CarbohydrateCalculatorKatchMcArdleTest extends CarbohydrateCalculatorTestBase {

    public CarbohydrateCalculatorKatchMcArdleTest() {
        super(BMRFormula.KATCH_MCARDLE);
    }

    @Test
    public void shouldShowAllowanceFor15PercentBodyFat() {
        // Arrange
        var expected = arrangeCalculation(45, MALE, 180, 80, SEDENTARY_OPTION, 15.0);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceFor22Point5PercentBodyFat() {
        // Arrange
        var expected = arrangeCalculation(45, MALE, 180, 80, SEDENTARY_OPTION, 22.5);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceForFemaleWith22Point5PercentBodyFat() {
        // Arrange
        var expected = arrangeCalculation(45, FEMALE, 180, 80, SEDENTARY_OPTION, 22.5);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }
}
