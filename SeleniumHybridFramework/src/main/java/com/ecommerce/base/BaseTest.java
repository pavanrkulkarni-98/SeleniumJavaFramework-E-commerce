package com.ecommerce.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.config.ConfigLoader;
import com.ecommerce.driver.DriverFactory;
import com.ecommerce.driver.DriverManager;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        WebDriver driver = DriverFactory.createDriver();
        DriverManager.setDriver(driver);

        String baseUrl = ConfigLoader.getProperty("url"); // match your ConfigLoader method/key
        if (baseUrl != null && !baseUrl.trim().isEmpty()) {
            DriverManager.getDriver().get(baseUrl.trim());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            DriverManager.unload();
        } catch (Exception e) {
            System.err.println("Failed to clean up WebDriver: " + e.getMessage(e));
        }
    }
}