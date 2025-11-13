package TestRunner;

import org.junit.runner.RunWith;  

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features ="src/test/resources", glue="StepDefinition", dryRun =false, tags="Login")
public class TestRunner {

}
