package com.conduit.base;

import com.conduit.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    protected String baseUrl;
    protected int implicitWait;

    @BeforeClass
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browser) {
        driver = DriverFactory.initDriver(browser);
        baseUrl = ConfigReader.get("base.url");
        implicitWait = Integer.parseInt(ConfigReader.get("implicit.wait"));
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(implicitWait));
        driver.get(baseUrl);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}

