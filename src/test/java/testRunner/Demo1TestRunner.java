package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/resources/features",
glue = "stepDefination", monochrome = true,
plugin = {"pretty", "html:target/html"})
public class Demo1TestRunner extends AbstractTestNGCucumberTests {
	
	
}
