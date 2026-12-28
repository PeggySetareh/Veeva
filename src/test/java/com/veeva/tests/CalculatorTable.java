package com.veeva.tests;

import com.veeva.utils.CarbohydrateCalculator.GoalResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class CalculatorTable {
    private CalculatorTable() {}

    static List<List<String>> format(List<GoalResult> results) {
        List<List<String>> table = new ArrayList<>();
        table.add(List.of("Goal", "Daily Calorie Allowance", "40%*", "55%*", "65%*", "75%*"));
        for (GoalResult row : results) {
            table.add(List.of(row.goal(), String.format(Locale.US, "%,d Calories", row.dailyCalories()),
                    row.grams40() + " grams", row.grams55() + " grams",
                    row.grams65() + " grams", row.grams75() + " grams"));
        }
        return table;
    }
}
