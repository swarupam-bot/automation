package com.codesmith.base;

import com.codesmith.driver.DriverFactory;
import com.codesmith.utils.ConfigManager;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

@Listeners(AllureTestNg.class)
public class BaseTest {
    protected WebDriver driver;

    @Parameters({"env", "platform"})
    @BeforeClass(alwaysRun = true)
    public void setUp(@Optional("staging") String env, @Optional("web") String platform) {
        ConfigManager.load(env);
        DriverFactory.init(platform);
        Object d = DriverFactory.getDriver();
        if (d instanceof WebDriver) this.driver = (WebDriver) d;
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitAll();
    }
}
