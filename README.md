# Carbohydrate Calculator Tests

A Selenium (Java) test for the [Carbohydrate Calculator](https://www.calculator.net/carbohydrate-calculator.html), built with Maven and TestNG using the Page Object Model.

The test fills in age, gender, height, weight and activity, presses **Calculate**, and checks every cell of the Result table.

## Requirements

- Google Chrome
- Java 25 or newer
- Maven 3.9 or newer
- Internet access (the test runs against the live site)

You don't need to install ChromeDriver. Selenium finds or downloads the right version.

## Setup (macOS)

Use one of these options.

### Option A: Homebrew

```bash
brew install openjdk@25 maven
echo 'export JAVA_HOME="$(brew --prefix openjdk@25)/libexec/openjdk.jdk/Contents/Home"' >> ~/.zshrc
source ~/.zshrc
```

If `brew` fails with `unknown or unsupported macOS version`, it is out of date. Run `brew update` and try again, or use Option B.

### Option B: Without Homebrew

This installs Java and Maven into `~/tools`:

```bash
mkdir -p ~/tools/jdk-25 ~/tools/maven
ARCH=$(uname -m | sed 's/x86_64/x64/; s/arm64/aarch64/')
curl -fL "https://api.adoptium.net/v3/binary/latest/25/ga/mac/$ARCH/jdk/hotspot/normal/eclipse" | tar xz -C ~/tools/jdk-25 --strip-components 1
curl -fL https://repo1.maven.org/maven2/org/apache/maven/apache-maven/3.9.9/apache-maven-3.9.9-bin.tar.gz | tar xz -C ~/tools/maven --strip-components 1
echo 'export JAVA_HOME="$HOME/tools/jdk-25/Contents/Home"' >> ~/.zshrc
echo 'export PATH="$JAVA_HOME/bin:$HOME/tools/maven/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
```

### Check the setup

```bash
mvn -version
```

This should print the Maven version and a Java version of 25 or newer.

## Run the tests

Run these from the project folder (the one containing `pom.xml`). The first run takes longer because Maven downloads the dependencies.

**Visible browser:** Chrome opens and you can watch each step.

```bash
mvn test
```

**Hidden browser (headless):** the test runs in the background with no window.

```bash
mvn test -Dheadless=true
```

A successful run ends with `BUILD SUCCESS`. Reports are saved in `target/surefire-reports`.

## Project structure

```
pom.xml                                   Dependencies and build settings
src/main/java/com/veeva/pages/
  CarbohydrateCalculatorPage.java         Page URL and element locators
src/test/java/com/veeva/pages/
  CarbohydrateCalculatorActions.java      Browser interactions, waits and result extraction
src/test/java/com/veeva/constants/
  Constants.java                          BMR formulas, calculator values and shared settings
  CarbohydrateCalculationConstants.java   Test fixtures, activity options and result formatting
src/test/java/com/veeva/tests/
  BaseTest.java                           Starts and closes the browser
  CarbohydrateCalculatorMifflinStJeorTest.java         The test case
```

## Changing the test data

The test in `CarbohydrateCalculatorMifflinStJeorTest.java` runs for both `"female"` and `"male"`. It uses the same age, gender, height, weight and activity for the form and the independent Mifflin-St Jeor calculation. `CalculatorTable` formats the five numeric rows for comparison with the website.

```java
import static com.veeva.constants.Constants.*;

var results = new CarbohydrateCalculator().Calculate(
        40, FEMALE, 162, 57, SEDENTARY, BMRFormula.MIFFLIN_ST_JEOR, null);
```

For Katch-McArdle, pass the body fat percentage as the final argument. For example, 22.5% body fat at 80 kg gives 62 kg of lean mass.

```java
var results = new CarbohydrateCalculator().Calculate(
        40, FEMALE, 162, 80, SEDENTARY,
        BMRFormula.KATCH_MCARDLE, 22.5);
```

The helper uses `double` arithmetic and rounds each cell independently from the unrounded goal calories. The default is `RoundingMode.HALF_UP` because the exact tie rule is unconfirmed. Pass another mode to the constructor to change it. Activity factors, goal offsets and 3.75 kcal/g are observed testing assumptions.

Run `mvn test -Dtest=CarbohydrateCalculationTest` for offline checks against fixed tables in `src/test/resources/data`. The Light, Moderate and Active fixtures follow the earlier browser observations for nine gram values that differed from the sample notes.

## Troubleshooting

| Problem | Fix |
|---|---|
| `Unable to locate a Java Runtime` or `mvn: command not found` | Repeat the setup steps, then open a new terminal. |
| Chrome doesn't start | Check that Google Chrome is installed and up to date. |
| The table assertion fails with unchanged inputs | The website may have changed its formula or layout. Compare the page with the expected table. |
