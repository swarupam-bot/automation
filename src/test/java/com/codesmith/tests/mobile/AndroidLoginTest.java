
package com.codesmith.tests.mobile;

import com.codesmith.actions.LoginPageActions;
import com.codesmith.base.BaseTest;
import com.codesmith.driver.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AndroidLoginTest extends BaseTest {
    @Test
    public void testAndroidLogin() {
        LoginPageActions login = new LoginPageActions((org.openqa.selenium.WebDriver) DriverFactory.getDriver());
        login.loginFromConfig();
        Assert.assertTrue(login.isLoginSuccessful(), "Login should succeed on Android");
    }
}
