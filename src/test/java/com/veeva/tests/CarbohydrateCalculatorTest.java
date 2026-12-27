package com.veeva.tests;

import com.veeva.pages.CarbohydrateCalculatorActions;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CarbohydrateCalculatorTest extends BaseTest {

    @Test
    public void shouldShowDailyCarbohydrateAllowance() {
        // Arrange
        List<List<String>> expected = List.of(
                List.of("Goal", "Daily Calorie Allowance", "40%*", "55%*", "65%*", "75%*"),
                List.of("Weight Maintenance", "2,007 Calories", "214 grams", "294 grams", "348 grams", "401 grams"),
                List.of("Lose 0.5 kg/week", "1,507 Calories", "161 grams", "221 grams", "261 grams", "301 grams"),
                List.of("Lose 1 kg/week", "1,007 Calories", "107 grams", "148 grams", "175 grams", "201 grams"),
                List.of("Gain 0.5 kg/week", "2,507 Calories", "267 grams", "368 grams", "435 grams", "501 grams"),
                List.of("Gain 1 kg/week", "3,007 Calories", "321 grams", "441 grams", "521 grams", "601 grams")
        );

        CarbohydrateCalculatorActions actions = new CarbohydrateCalculatorActions(driver);
        actions.open();
        actions.selectMetricUnits();
        actions.enterAge(30);
        actions.selectGender("female");
        actions.enterHeightCm(165);
        actions.enterWeightKg(65);
        actions.selectActivity("Moderate: exercise 4-5 times/week");

        // Act
        actions.clickCalculate();
        List<List<String>> actual = actions.getResultTable();

        // Assert
        assertThat(actual).isEqualTo(expected);
    }
}
