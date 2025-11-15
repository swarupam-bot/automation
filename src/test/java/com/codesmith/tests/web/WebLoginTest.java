
package com.codesmith.tests.web;

import com.codesmith.actions.LoginPageActions;
import com.codesmith.base.BaseTest;
import com.codesmith.utils.ConfigManager;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebLoginTest extends BaseTest {
    @Test(groups = {"smoke","regression"})
    @Description("Validates login functionality for Web")
    public void testWebLogin() {
        driver.get(ConfigManager.get("base.url"));
        LoginPageActions login = new LoginPageActions(driver);
      login.loginFromConfig();
       // login.loginWith(ConfigManager.get("adminUsername"), ConfigManager.get("adminPassword"));
        Assert.assertTrue(login.isLoginSuccessful(), "Login should succeed on web");
    }
}
