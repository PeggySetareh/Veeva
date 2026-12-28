package com.veeva.tests;

import com.veeva.utils.BMRFormula;
import com.veeva.utils.CarbohydrateCalculator;
import com.veeva.utils.CarbohydrateCalculator.GoalResult;
import com.veeva.utils.JsonDataLoader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;

import static java.math.BigDecimal.valueOf;
import static org.assertj.core.api.Assertions.assertThat;

public class CarbohydrateCalculationTest {

    @DataProvider
    public Object[][] referenceCases() {
        return new Object[][] {
                {30, 165, 65, "Moderate", "carbohydrate-expected"},
                {40, 162, 57, "Sedentary", "sedentary"},
                {40, 162, 57, "Light", "light"},
                {40, 162, 57, "Moderate", "moderate"},
                {40, 162, 57, "Active", "active"},
                {40, 162, 57, "Very Active", "very-active"},
                {40, 162, 57, "Extra Active", "extra-active"}
        };
    }

    @Test(dataProvider = "referenceCases")
    public void matchesReferenceTable(int age, int heightCm, int weightKg, String activity,
                                      String fixture) throws IOException {
        // Arrange
        var calculator = new CarbohydrateCalculator();
        var expected = JsonDataLoader.loadTable("/data/" + fixture + ".json");

        // Act
        var results = calculator.Calculate(
                age, "female", valueOf(heightCm), valueOf(weightKg), activity, BMRFormula.MIFFLIN_ST_JEOR, null);

        // Assert
        assertThat(CalculatorTable.format(results)).isEqualTo(expected);
    }

    @Test
    public void appliesConfiguredRoundingToCaloriesAndGrams() {
        // Arrange
        var calculator = new CarbohydrateCalculator(RoundingMode.DOWN);

        // Act
        var results = calculator.Calculate(
                40, "female", valueOf(162), valueOf(57), "Light", BMRFormula.MIFFLIN_ST_JEOR, null);

        // Assert
        assertThat(results.getFirst()).isEqualTo(new GoalResult("Weight Maintenance", 1679, 179, 246, 291, 335));
    }

    @Test
    public void calculatesKatchMcArdleWithFractionalBodyFatPercentage() {
        // 80 kg at 22.5% body fat gives 62 kg lean mass and a BMR of 1709.2 kcal.
        var results = new CarbohydrateCalculator().Calculate(
                40, "female", valueOf(162), valueOf(80), "Sedentary", BMRFormula.KATCH_MCARDLE, valueOf(22.5));

        assertThat(results.getFirst()).isEqualTo(new GoalResult("Weight Maintenance", 2051, 219, 301, 356, 410));
    }

    @DataProvider
    public Object[][] invalidBodyFatPercentages() {
        return new Object[][] {{null}, {valueOf(-0.1)}, {valueOf(100.1)}};
    }

    @Test(dataProvider = "invalidBodyFatPercentages", expectedExceptions = IllegalArgumentException.class)
    public void rejectsInvalidKatchMcArdleBodyFat(BigDecimal bodyFatPercentage) {
        new CarbohydrateCalculator().Calculate(
                40, "female", valueOf(162), valueOf(80), "Sedentary", BMRFormula.KATCH_MCARDLE, bodyFatPercentage);
    }
}
