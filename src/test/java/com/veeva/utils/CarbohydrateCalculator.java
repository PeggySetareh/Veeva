package com.veeva.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

import static java.math.BigDecimal.valueOf;

/** Test reference using observed calculator factors and offsets. */
public final class CarbohydrateCalculator {
    private static final BigDecimal KCAL_PER_GRAM = new BigDecimal("3.75");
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
    public List<GoalResult> Calculate(int age, String gender, BigDecimal heightCm, BigDecimal weightKg,
                                         String activityLevel, BMRFormula formula, BigDecimal bodyFatPercentage) {
        BigDecimal bmr = switch (formula) {
            case MIFFLIN_ST_JEOR -> mifflinStJeor(age, gender, heightCm, weightKg);
            case KATCH_MCARDLE -> katchMcArdle(weightKg, bodyFatPercentage);
        };
        BigDecimal maintenance = bmr.multiply(activityFactor(activityLevel));

        return List.of(
                row("Weight Maintenance", maintenance),
                row("Lose 0.5 kg/week", maintenance.subtract(valueOf(500))),
                row("Lose 1 kg/week", maintenance.subtract(valueOf(1000))),
                row("Gain 0.5 kg/week", maintenance.add(valueOf(500))),
                row("Gain 1 kg/week", maintenance.add(valueOf(1000)))
        );
    }

    private static BigDecimal mifflinStJeor(int age, String gender, BigDecimal heightCm, BigDecimal weightKg) {
        int genderOffset = switch (gender.strip().toLowerCase(Locale.ROOT)) {
            case "female" -> -161;
            case "male" -> 5;
            default -> throw new IllegalArgumentException("Unknown gender: " + gender);
        };
        return weightKg.multiply(BigDecimal.TEN)
                .add(heightCm.multiply(new BigDecimal("6.25")))
                .subtract(valueOf(age).multiply(valueOf(5)))
                .add(valueOf(genderOffset));
    }

    private static BigDecimal katchMcArdle(BigDecimal weightKg, BigDecimal bodyFatPercentage) {
        if (bodyFatPercentage == null || bodyFatPercentage.signum() < 0
                || bodyFatPercentage.compareTo(valueOf(100)) > 0) {
            throw new IllegalArgumentException("Katch-McArdle requires a body fat percentage between 0 and 100");
        }
        BigDecimal leanMassKg = weightKg.multiply(BigDecimal.ONE.subtract(bodyFatPercentage.movePointLeft(2)));
        return valueOf(370).add(new BigDecimal("21.6").multiply(leanMassKg));
    }

    private static BigDecimal activityFactor(String activityLevel) {
        return switch (activityLevel.strip().toLowerCase(Locale.ROOT)) {
            case "sedentary" -> new BigDecimal("1.2");
            case "light" -> new BigDecimal("1.375");
            case "moderate" -> new BigDecimal("1.465");
            case "active" -> new BigDecimal("1.55");
            case "very active" -> new BigDecimal("1.725");
            case "extra active" -> new BigDecimal("1.9");
            default -> throw new IllegalArgumentException("Unknown activity level: " + activityLevel);
        };
    }

    private GoalResult row(String goal, BigDecimal calories) {
        // Each cell is rounded independently from the exact goal allowance.
        return new GoalResult(goal, calories.setScale(0, rounding).longValueExact(),
                grams(calories, 40), grams(calories, 55), grams(calories, 65), grams(calories, 75));
    }

    private long grams(BigDecimal calories, int percent) {
        return calories.multiply(valueOf(percent, 2)).divide(KCAL_PER_GRAM, 0, rounding).longValueExact();
    }
}
