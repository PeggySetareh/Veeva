package com.veeva.tests;

import com.veeva.utils.CarbohydrateCalculator;
import com.veeva.utils.CarbohydrateCalculator.GoalResult;
import com.veeva.utils.JsonDataLoader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.math.RoundingMode;

import static com.veeva.constants.CarbohydrateCalculationConstants.*;
import static com.veeva.constants.Constants.*;
import static org.assertj.core.api.Assertions.assertThat;

public class CarbohydrateCalculationTest {

    @DataProvider(name = REFERENCE_CASES)
    public Object[][] referenceCases() {
        return new Object[][] {
                {30, 165, 65, MODERATE, REFERENCE_FIXTURE},
                {40, 162, 57, SEDENTARY, SEDENTARY_FIXTURE},
                {40, 162, 57, LIGHT, LIGHT_FIXTURE},
                {40, 162, 57, MODERATE, MODERATE_FIXTURE},
                {40, 162, 57, ACTIVE, ACTIVE_FIXTURE},
                {40, 162, 57, VERY_ACTIVE, VERY_ACTIVE_FIXTURE},
                {40, 162, 57, EXTRA_ACTIVE, EXTRA_ACTIVE_FIXTURE}
        };
    }

    @Test(dataProvider = REFERENCE_CASES)
    public void matchesReferenceTable(int age, int heightCm, int weightKg, String activity,
                                      String fixture) throws IOException {
        // Arrange
        var calculator = new CarbohydrateCalculator();
        var expected = JsonDataLoader.loadTable(fixture);

        // Act
        var results = calculator.Calculate(
                age, FEMALE, heightCm, weightKg, activity, BMRFormula.MIFFLIN_ST_JEOR, null);

        // Assert
        assertThat(CalculatorTable.format(results)).isEqualTo(expected);
    }

    @Test
    public void appliesConfiguredRoundingToCaloriesAndGrams() {
        // Arrange
        var calculator = new CarbohydrateCalculator(RoundingMode.DOWN);

        // Act
        var results = calculator.Calculate(
                40, FEMALE, 162, 57, LIGHT, BMRFormula.MIFFLIN_ST_JEOR, null);

        // Assert
        assertThat(results.getFirst()).isEqualTo(new GoalResult(WEIGHT_MAINTENANCE, 1679, 179, 246, 291, 335));
    }

    @Test
    public void calculatesKatchMcArdleWithFractionalBodyFatPercentage() {
        // 80 kg at 22.5% body fat gives 62 kg lean mass and a BMR of 1709.2 kcal.
        var results = new CarbohydrateCalculator().Calculate(
                40, FEMALE, 162, 80, SEDENTARY, BMRFormula.KATCH_MCARDLE, 22.5);

        assertThat(results.getFirst()).isEqualTo(new GoalResult(WEIGHT_MAINTENANCE, 2051, 219, 301, 356, 410));
    }

    @DataProvider(name = INVALID_BODY_FAT_PERCENTAGES)
    public Object[][] invalidBodyFatPercentages() {
        return new Object[][] {{null}, {-0.1}, {100.1}};
    }

    @Test(dataProvider = INVALID_BODY_FAT_PERCENTAGES, expectedExceptions = IllegalArgumentException.class)
    public void rejectsInvalidKatchMcArdleBodyFat(Double bodyFatPercentage) {
        new CarbohydrateCalculator().Calculate(
                40, FEMALE, 162, 80, SEDENTARY, BMRFormula.KATCH_MCARDLE, bodyFatPercentage);
    }
}
