package TestRunnerClass;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

//pretty: This plugin formats the output in a readable way for the console. It adds indentation and displays the steps clearly, 
//        making it easier to follow the test execution. This is particularly useful during development and debugging, 
//        as it helps visualize each step's result directly in the console.



@RunWith(Cucumber.class)
@CucumberOptions(features = { "src\\test\\resources\\Features" }, 
                 glue = {"StepDefination" }, 
                 monochrome = true, 
                 plugin = {"pretty","html:target/HtmlReport/HtmlReports.html",
                		            "json:target/JSONReports/report.json",
                		            "junit:target/JUnitReports/report.xml"})
public class TestRunner {

}