package Cucumber2301;

import org.junit.runner.RunWith;

import io.cucumber.junit.*;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features="src/test/java/Cucumber2301",//feature file package name
		glue="Cucumber2301",//package name of step definition file
		tags="@TestCaseNo:1 or @TestCaseNo:2",
		//tags="@TestCaseNo:1 or @TestCaseNo:2", //tag name which we want to execute
		//tags="@SmokeNikita",
		plugin= {"pretty","html:target/CucumberReport.html"}	
		)

public class TestRunner extends AbstractTestNGCucumberTests
{
	
}


