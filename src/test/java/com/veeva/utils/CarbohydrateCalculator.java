package com.veeva.utils;

import com.google.common.math.DoubleMath;

import java.math.RoundingMode;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import static com.veeva.constants.Constants.*;

/** Test reference using observed calculator factors and offsets. */
public final class CarbohydrateCalculator {
    private static final double KCAL_PER_GRAM = 3.75;
    private final RoundingMode rounding;

    public record GoalResult(String goal, long dailyCalories, long grams40, long grams55,
                             long grams65, long grams75) {}

    public CarbohydrateCalculator() {
        this(RoundingMode.HALF_UP);
    }

    public CarbohydrateCalculator(RoundingMode rounding) {
        this.rounding = Objects.requireNonNull(rounding);
    }

    /** Pass null for Mifflin-St Jeor or a body fat percentage (e.g. 22.5) for Katch-McArdle. */
    public List<GoalResult> Calculate(double age, String gender, double heightCm, double weightKg,
                                      String activityLevel, BMRFormula formula, Double bodyFatPercentage) {
        double bmr = switch (formula) {
            case MIFFLIN_ST_JEOR -> mifflinStJeor(age, gender, heightCm, weightKg);
            case KATCH_MCARDLE -> katchMcArdle(weightKg, bodyFatPercentage);
        };
        double maintenance = bmr * activityFactor(activityLevel);

        return List.of(
                row(WEIGHT_MAINTENANCE, maintenance),
                row(LOSE_HALF_KG, maintenance - 500),
                row(LOSE_ONE_KG, maintenance - 1000),
                row(GAIN_HALF_KG, maintenance + 500),
                row(GAIN_ONE_KG, maintenance + 1000)
        );
    }

    private static double mifflinStJeor(double age, String gender, double heightCm, double weightKg) {
        int genderOffset = switch (gender.strip().toLowerCase(Locale.ROOT)) {
            case FEMALE -> -161;
            case MALE -> 5;
            default -> throw new IllegalArgumentException("Unknown gender: " + gender);
        };
        return 10 * weightKg + 6.25 * heightCm - 5 * age + genderOffset;
    }

    private static double katchMcArdle(double weightKg, Double bodyFatPercentage) {
        if (bodyFatPercentage == null || !Double.isFinite(bodyFatPercentage)
                || bodyFatPercentage < 0 || bodyFatPercentage > 100) {
            throw new IllegalArgumentException("Katch-McArdle requires a body fat percentage between 0 and 100");
        }
        double leanMassKg = weightKg * (100 - bodyFatPercentage) / 100;
        return 370 + 21.6 * leanMassKg;
    }

    private static double activityFactor(String activityLevel) {
        return switch (activityLevel.strip().toLowerCase(Locale.ROOT)) {
            case SEDENTARY -> 1.2;
            case LIGHT -> 1.375;
            case MODERATE -> 1.465;
            case ACTIVE -> 1.55;
            case VERY_ACTIVE -> 1.725;
            case EXTRA_ACTIVE -> 1.9;
            default -> throw new IllegalArgumentException("Unknown activity level: " + activityLevel);
        };
    }

    private GoalResult row(String goal, double calories) {
        // Each cell is rounded independently from the unrounded goal calories.
        return new GoalResult(goal, DoubleMath.roundToLong(calories, rounding),
                grams(calories, 40), grams(calories, 55), grams(calories, 65), grams(calories, 75));
    }

    private long grams(double calories, int percent) {
        return DoubleMath.roundToLong(calories * percent / (100 * KCAL_PER_GRAM), rounding);
    }
}
