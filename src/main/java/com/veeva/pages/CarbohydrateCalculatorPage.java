package com.veeva.pages;

import org.openqa.selenium.By;

public final class CarbohydrateCalculatorPage {

    static final String URL = "https://www.calculator.net/carbohydrate-calculator.html";

    static final By METRIC_UNITS_TAB = By.xpath("//div[@id='topmenu']//a[contains(@onclick, 'metric')]");
    static final By AGE_INPUT = By.id("cage");
    static final By MALE_OPTION = By.cssSelector("label[for='csex1']");
    static final By FEMALE_OPTION = By.cssSelector("label[for='csex2']");
    static final By HEIGHT_INPUT = By.id("cheightmeter");
    static final By WEIGHT_INPUT = By.id("ckg");
    static final By ACTIVITY_DROPDOWN = By.id("cactivity");
    static final By SETTINGS_TOGGLE = By.cssSelector("#ccsettingtitle a");
    static final By MIFFLIN_ST_JEOR_OPTION = By.cssSelector("label[for='cformula1']");
    static final By KATCH_MCARDLE_OPTION = By.cssSelector("label[for='cformula2']");
    static final By BODY_FAT_PERCENTAGE_INPUT = By.name("cfatpct");
    static final By FORMULA_RADIO = By.cssSelector("input[name='cformula']");
    static final By CALCULATE_BUTTON = By.cssSelector("input[value='Calculate']");
    static final By VALIDATION_ERROR = By.cssSelector("#content font[color='red']");
    static final By RESULT_TABLE = By.cssSelector("h2.h2result ~ table.cinfoT");
    static final By RESULT_ROW = By.tagName("tr");
    static final By RESULT_CELL = By.tagName("td");

    private CarbohydrateCalculatorPage() {
    }
}
