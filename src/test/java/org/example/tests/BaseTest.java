package org.example.tests;

import org.example.driver.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {
        logger.info("Initializing WebDriver thread instance.");
        DriverFactory.initDriver();
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down WebDriver thread instance.");
        DriverFactory.quitDriver();
    }
}