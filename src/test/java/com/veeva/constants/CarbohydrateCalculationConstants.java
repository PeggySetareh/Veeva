package com.veeva.constants;

import java.util.List;

public final class CarbohydrateCalculationConstants {
    private CarbohydrateCalculationConstants() {}

    // Activity dropdown
    public static final String ACTIVITY_SEPARATOR = ":";
    public static final String SEDENTARY_OPTION = "Sedentary: little or no exercise";
    public static final String LIGHT_OPTION = "Light: exercise 1-3 times/week";
    public static final String MODERATE_OPTION = "Moderate: exercise 4-5 times/week";
    public static final String ACTIVE_OPTION = "Active: daily exercise or intense exercise 3-4 times/week";
    public static final String VERY_ACTIVE_OPTION = "Very Active: intense exercise 6-7 times/week";
    public static final String EXTRA_ACTIVE_OPTION = "Extra Active: very intense exercise daily, or physical job";

    // Result table
    public static final List<String> RESULT_HEADERS = List.of(
            "Goal", "Daily Calorie Allowance", "40%*", "55%*", "65%*", "75%*");
    public static final String CALORIES_FORMAT = "%,d Calories";
    public static final String GRAMS_SUFFIX = " grams";

    // Test data
    public static final String REFERENCE_CASES = "referenceCases";
    public static final String INVALID_BODY_FAT_PERCENTAGES = "invalidBodyFatPercentages";
    public static final String REFERENCE_FIXTURE = "/data/carbohydrate-expected.json";
    public static final String SEDENTARY_FIXTURE = "/data/sedentary.json";
    public static final String LIGHT_FIXTURE = "/data/light.json";
    public static final String MODERATE_FIXTURE = "/data/moderate.json";
    public static final String ACTIVE_FIXTURE = "/data/active.json";
    public static final String VERY_ACTIVE_FIXTURE = "/data/very-active.json";
    public static final String EXTRA_ACTIVE_FIXTURE = "/data/extra-active.json";
}
