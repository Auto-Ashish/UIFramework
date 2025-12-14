package com.baseclass;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;
import java.io.IOException;

/**
 * Author: Ashish
 * Date: 08/12/25
 * Description: TODO
 */
public class BaseClass {

    // Thread-safe driver for parallel execution
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    /**
     * Setup WebDriver based on browser name
     */
    public static void initializeDriver(String browserName) {

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            driver.set(new ChromeDriver(options));
        }

        else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--width=1280");
            options.addArguments("--height=800");
            driver.set(new FirefoxDriver(options));
        }

        else if (browserName.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--start-maximized");
            driver.set(new EdgeDriver(options));
        }

        else {
            throw new RuntimeException("❌ Browser not supported: " + browserName);
        }

        // Optional implicit wait
        getDriver().manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
    }

    public void getScreenshot() throws IOException {

       File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
       File dest = new File("path/screenshot.png");
        FileUtils.copyFile(src,dest);
    }

    /**
     * Quit the driver
     */
    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }
}
