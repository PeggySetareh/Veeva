package com.veeva.tests;

import org.testng.annotations.Test;

import com.veeva.constants.Constants.BMRFormula;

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

    @Test(description = "Test ID = CH-KMA-001")
    public void verify_KatchMcArdle_ValidMetricUnitsInputs_Female() {
        // Arrange
        var expected = arrangeCalculation(40, FEMALE, 162, 57, SEDENTARY_OPTION, 31.7);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test(description = "Test ID = CH-KMA-002")
    public void verify_KatchMcArdle_ValidMetricUnitsInputs_Male() {
        // Arrange
        var expected = arrangeCalculation(40, MALE, 162, 57, SEDENTARY_OPTION, 21.5);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test(description = "Test ID = CH-KMA-008")
    public void verify_KatchMcArdle_AgeChange_Female() {
        // Arrange
        var expected = arrangeCalculation(20, FEMALE, 162, 57, EXTRA_ACTIVE_OPTION, 31.7);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test(description = "Test ID = CH-KMA-013")
    public void verify_KatchMcArdle_HeightChange_Male() {
        // Arrange
        var expected = arrangeCalculation(20, MALE, 172, 67, EXTRA_ACTIVE_OPTION, (double)20);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }
}
