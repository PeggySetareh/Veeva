package com.veeva.tests;

import com.veeva.utils.CarbohydrateCalculator.GoalResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static com.veeva.constants.CarbohydrateCalculationConstants.*;

final class CalculatorTable {
    private CalculatorTable() {}

    static List<List<String>> format(List<GoalResult> results) {
        List<List<String>> table = new ArrayList<>();
        table.add(RESULT_HEADERS);
        for (GoalResult row : results) {
            table.add(List.of(row.goal(), String.format(Locale.US, CALORIES_FORMAT, row.dailyCalories()),
                    row.grams40() + GRAMS_SUFFIX, row.grams55() + GRAMS_SUFFIX,
                    row.grams65() + GRAMS_SUFFIX, row.grams75() + GRAMS_SUFFIX));
        }
        return table;
    }
}
