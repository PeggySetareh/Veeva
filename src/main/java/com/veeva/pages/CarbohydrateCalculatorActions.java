package com.veeva.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CarbohydrateCalculatorActions {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CarbohydrateCalculatorActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(CarbohydrateCalculatorPage.URL);
        wait.until(ExpectedConditions.elementToBeClickable(CarbohydrateCalculatorPage.CALCULATE_BUTTON));
    }

    public void selectMetricUnits() {
        // Clicking a unit tab submits the form, so only do it when metric is not already active.
        if (!driver.findElement(CarbohydrateCalculatorPage.HEIGHT_INPUT).isDisplayed()) {
            driver.findElement(CarbohydrateCalculatorPage.METRIC_UNITS_TAB).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(CarbohydrateCalculatorPage.HEIGHT_INPUT));
        }
    }

    public void enterAge(int age) {
        type(CarbohydrateCalculatorPage.AGE_INPUT, age);
    }

    public void selectGender(String gender) {
        switch (gender.toLowerCase()) {
            case "male" -> driver.findElement(CarbohydrateCalculatorPage.MALE_OPTION).click();
            case "female" -> driver.findElement(CarbohydrateCalculatorPage.FEMALE_OPTION).click();
            default -> throw new IllegalArgumentException("Unknown gender: " + gender);
        }
    }

    public void enterHeightCm(int height) {
        type(CarbohydrateCalculatorPage.HEIGHT_INPUT, height);
    }

    public void enterWeightKg(int weight) {
        type(CarbohydrateCalculatorPage.WEIGHT_INPUT, weight);
    }

    public void selectActivity(String activity) {
        new Select(driver.findElement(CarbohydrateCalculatorPage.ACTIVITY_DROPDOWN)).selectByVisibleText(activity);
    }

    public void clickCalculate() {
        WebElement button = driver.findElement(CarbohydrateCalculatorPage.CALCULATE_BUTTON);
        button.click();
        wait.until(ExpectedConditions.stalenessOf(button));
    }

    /** Returns every row of the result table, header included, as a list of cell texts. */
    public List<List<String>> getResultTable() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CarbohydrateCalculatorPage.RESULT_TABLE))
                .findElements(CarbohydrateCalculatorPage.RESULT_ROW).stream()
                .map(row -> row.findElements(CarbohydrateCalculatorPage.RESULT_CELL).stream()
                        .map(cell -> cell.getText().trim())
                        .toList())
                .toList();
    }

    private void type(By locator, int value) {
        WebElement input = driver.findElement(locator);
        input.clear();
        input.sendKeys(String.valueOf(value));
    }
}
