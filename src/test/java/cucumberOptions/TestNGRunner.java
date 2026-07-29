package cucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(features="src/test/java/features",glue="stepDefinitions",monochrome=true,tags="@PlaceOrder or @OffersPage",plugin= {"html:target/cucumber.html","json:target/cucumber.json","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:","rerun:target/failed_scenarios.txt"})
public class TestNGRunner extends AbstractTestNGCucumberTests{
//How to Run the Cucumber Scenarios parallely, How the two browsers will run at a time?
	//Ans is by calling the Scenarios method from the parent class
	@Override
	@DataProvider(parallel=true)
	public Object[][] scenarios()
	{
	return super.scenarios();	
	}
}
//AbstractTestNGCucumberTests- class responsible for running the Cucumber scenario's written in feature file using the TestNG'