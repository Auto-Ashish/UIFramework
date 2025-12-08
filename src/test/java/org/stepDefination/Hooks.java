package org.stepDefination;

import com.baseclass.BaseClass;
import com.utility.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Author: Ashish
 * Date: 08/12/25
 * Description: TODO
 */
public class Hooks {

    BaseClass baseClass= new BaseClass();
    @Before
    public void launchBrowser() {
        ConfigReader.initProperties();
        String browser = ConfigReader.get("browser");
        BaseClass.initializeDriver(browser);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            final byte[] screenshot = ((TakesScreenshot) BaseClass.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed Screenshot");
        }
        BaseClass.quitDriver();
    }
}
