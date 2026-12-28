package com.veeva.tests;

import com.veeva.utils.BMRFormula;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for Mifflin-St Jeor formula in the carbohydrate calculator.
 * For female: BMR = (10 × weight in kg) + (6.25 × height in cm) − (5 × age in years) − 161
 * For male: BMR = (10 × weight in kg) + (6.25 × height in cm) − (5 × age in years) + 5
 * Activity factor
 * Sedentary: little or no exercise = 1.2
 * Light: exercise 1-3 times/week = 1.375
 * Moderate: exercise 4-5 times/week = 1.465
 * Active: daily exercise or intense exercise 3-4 times/week = 1.55
 * Very active: intense exercise 6-7 times/week = 1.725
 * Extra active: very intense exercise daily, or physical job = 1.9
 * Daily calorie needs = BMR × activity factor
 */
public class CarbohydrateCalculatorMifflinStJeorTest extends CarbohydrateCalculatorTestBase {

    public CarbohydrateCalculatorMifflinStJeorTest() {
        super(BMRFormula.MIFFLIN_ST_JEOR);
    }

    @Test
    public void shouldShowAllowanceForModeratelyActiveFemale() {
        // Arrange
        var expected = arrangeCalculation(30, "female", 165, 65, "Moderate: exercise 4-5 times/week", null);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceForModeratelyActiveMale() {
        // Arrange
        var expected = arrangeCalculation(30, "male", 165, 65, "Moderate: exercise 4-5 times/week", null);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceForLightlyActiveFemale() {
        // Arrange
        var expected = arrangeCalculation(40, "female", 162, 57, "Light: exercise 1-3 times/week", null);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceForSedentaryMale() {
        // Arrange
        var expected = arrangeCalculation(45, "male", 180, 80, "Sedentary: little or no exercise", null);

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }
}
