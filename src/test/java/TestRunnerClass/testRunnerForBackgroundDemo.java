package TestRunnerClass;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src\\test\\resources\\BackgroundFolder"},glue= {"BackgroundSteps"},monochrome = true
                   )
public class testRunnerForBackgroundDemo {

}
