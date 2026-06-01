package com.curahealth.base;

import com.curahealth.utils.ConfigReader;
import com.curahealth.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        DriverFactory.initializeDriver();
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected void openConfiguredPath(String pathKey) {
        driver.get(ConfigReader.get("baseUrl") + ConfigReader.get(pathKey));
    }
}