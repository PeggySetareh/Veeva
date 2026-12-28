package com.veeva.tests;

import com.veeva.pages.CarbohydrateCalculatorActions;
import com.veeva.utils.BMRFormula;
import com.veeva.utils.CarbohydrateCalculator;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static java.math.BigDecimal.valueOf;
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
public class CarbohydrateCalculatorMifflinStJeorTest extends BaseTest {

    private static final BMRFormula MIFFLIN_ST_JEOR_FORMULA = BMRFormula.MIFFLIN_ST_JEOR;
    private CarbohydrateCalculatorActions actions;

    @Override
    @BeforeClass
    public void setUp() {
        super.setUp();
        actions = new CarbohydrateCalculatorActions(driver);
        actions.open();
        actions.selectMetricUnits();
        actions.selectBMRFormula(MIFFLIN_ST_JEOR_FORMULA);
    }

    @Override
    @AfterClass(alwaysRun = true)
    public void tearDown() {
        super.tearDown();
    }

    @Test
    public void shouldShowAllowanceForModeratelyActiveFemale() {
        // Arrange
        var expected = arrangeCalculation(30, "female", 165, 65, "Moderate: exercise 4-5 times/week");

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceForModeratelyActiveMale() {
        // Arrange
        var expected = arrangeCalculation(30, "male", 165, 65, "Moderate: exercise 4-5 times/week");

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceForLightlyActiveFemale() {
        // Arrange
        var expected = arrangeCalculation(40, "female", 162, 57, "Light: exercise 1-3 times/week");

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    public void shouldShowAllowanceForSedentaryMale() {
        // Arrange
        var expected = arrangeCalculation(45, "male", 180, 80, "Sedentary: little or no exercise");

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }

    private List<List<String>> arrangeCalculation(
            int age, String gender, int heightCm, int weightKg, String activity) {
        actions.enterAge(age);
        actions.selectGender(gender);
        actions.enterHeightCm(heightCm);
        actions.enterWeightKg(weightKg);
        actions.selectActivity(activity);

        String activityLevel = activity.split(":", 2)[0];
        var calculator = new CarbohydrateCalculator();
        return CalculatorTable.format(calculator.Calculate(
                age, gender, valueOf(heightCm), valueOf(weightKg), activityLevel, MIFFLIN_ST_JEOR_FORMULA, null));
    }
}
