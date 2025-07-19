package testRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src/test/resources/features"},
   glue = {"stepDefinitions","hooks"},
   tags = "@sanity",
 plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"})

public class runnerclass extends AbstractTestNGCucumberTests {


}
