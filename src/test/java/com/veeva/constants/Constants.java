package com.veeva.constants;

public final class Constants {
    private Constants() {}

    public enum BMRFormula {
        MIFFLIN_ST_JEOR,
        KATCH_MCARDLE
    }

    // Calculator inputs
    public static final String MALE = "male";
    public static final String FEMALE = "female";
    public static final String SEDENTARY = "sedentary";
    public static final String LIGHT = "light";
    public static final String MODERATE = "moderate";
    public static final String ACTIVE = "active";
    public static final String VERY_ACTIVE = "very active";
    public static final String EXTRA_ACTIVE = "extra active";

    // Weight goals
    public static final String WEIGHT_MAINTENANCE = "Weight Maintenance";
    public static final String LOSE_HALF_KG = "Lose 0.5 kg/week";
    public static final String LOSE_ONE_KG = "Lose 1 kg/week";
    public static final String GAIN_HALF_KG = "Gain 0.5 kg/week";
    public static final String GAIN_ONE_KG = "Gain 1 kg/week";
}
