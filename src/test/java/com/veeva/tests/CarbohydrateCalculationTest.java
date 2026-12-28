package com.veeva.tests;

import com.veeva.utils.CarbohydrateCalculator;
import com.veeva.utils.CarbohydrateCalculator.GoalResult;
import com.veeva.utils.JsonDataLoader;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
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
        var results = calculator.BMRCalculate(age, "female", valueOf(heightCm), valueOf(weightKg), activity);

        // Assert
        assertThat(CalculatorTable.format(results)).isEqualTo(expected);
    }

    @Test
    public void appliesConfiguredRoundingToCaloriesAndGrams() {
        // Arrange
        var calculator = new CarbohydrateCalculator(RoundingMode.DOWN);

        // Act
        var results = calculator.BMRCalculate(40, "female", valueOf(162), valueOf(57), "Light");

        // Assert
        assertThat(results.getFirst()).isEqualTo(new GoalResult("Weight Maintenance", 1679, 179, 246, 291, 335));
    }
}
