package com.veeva.tests;

import com.veeva.pages.CarbohydrateCalculatorActions;
import com.veeva.utils.BMRFormula;
import com.veeva.utils.CarbohydrateCalculator;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.util.List;

import static java.math.BigDecimal.valueOf;

public abstract class CarbohydrateCalculatorTestBase extends BaseTest {

    private final BMRFormula formula;
    protected CarbohydrateCalculatorActions actions;

    protected CarbohydrateCalculatorTestBase(BMRFormula formula) {
        this.formula = formula;
    }

    @Override
    @BeforeClass
    public void setUp() {
        super.setUp();
        actions = new CarbohydrateCalculatorActions(driver);
        actions.open();
        actions.selectMetricUnits();
        actions.selectBMRFormula(formula);
    }

    @Override
    @AfterClass(alwaysRun = true)
    public void tearDown() {
        super.tearDown();
    }

    protected List<List<String>> arrangeCalculation(
            int age, String gender, int heightCm, int weightKg, String activity, Double bodyFatPercentage) {
        actions.enterAge(age);
        actions.selectGender(gender);
        actions.enterHeightCm(heightCm);
        actions.enterWeightKg(weightKg);
        actions.selectActivity(activity);
        if (bodyFatPercentage != null) {
            actions.enterBodyFatPercentage(bodyFatPercentage);
        }

        String activityLevel = activity.split(":", 2)[0];
        var calculator = new CarbohydrateCalculator();
        return CalculatorTable.format(calculator.Calculate(
                age, gender, valueOf(heightCm), valueOf(weightKg), activityLevel,
                formula, bodyFatPercentage == null ? null : valueOf(bodyFatPercentage)));
    }
}
