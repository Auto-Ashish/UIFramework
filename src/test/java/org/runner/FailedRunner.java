
package org.runner;


/**
 * Author: Ashish
 * Date: 08/12/25
 * Description: TODO
 *//*



import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/feature/createOrder.feature",

        glue = {"org/stepDefination"},

        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json"
        },

        monochrome = true,
        tags = "@login2"
)

public class FailedRunner {
}
*/


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/feature/createOrder.feature",
        glue = {"org.stepDefinition"},
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber.json"
        },
        monochrome = true,
        tags = "@login2"
)
public class FailedRunner extends AbstractTestNGCucumberTests {
}