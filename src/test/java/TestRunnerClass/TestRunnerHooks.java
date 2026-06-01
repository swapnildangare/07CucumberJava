package TestRunnerClass;

import org.junit.runner.RunWith;

//for json report = json:target/JSONReports/report.json
//note for json report we need to create folder JSONReports name for above case only

//for junit report = junit:target/JUnitReports/report.xml
//note for junit report we need to create folder JUnitReports name for above case only

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src\\test\\resources\\HooksDemo"},glue= {"stepsForHooks"},monochrome = true
                  )
public class TestRunnerHooks {

}