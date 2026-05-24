package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = "stepDefinations",
		plugin = {"pretty", "html:target/cucumber-report.html"}
		) 
public class Runners extends AbstractTestNGCucumberTests{

}
