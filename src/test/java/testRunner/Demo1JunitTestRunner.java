package testRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/main/resources/features/Demo1.feature",
glue = "stepDefination",
plugin = {"pretty", "html:target/junitReport/cucumber-report.html"},
monochrome = true)
public class Demo1JunitTestRunner {
}
