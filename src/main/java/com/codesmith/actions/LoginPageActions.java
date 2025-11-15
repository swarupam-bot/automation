
package com.codesmith.actions;

import com.codesmith.locators.LoginPageLocators;
import com.codesmith.utils.CommonActions;
import com.codesmith.utils.ConfigManager;
import org.openqa.selenium.WebDriver;

public class LoginPageActions {
    private LoginPageLocators locators;
    private CommonActions actions;

    public LoginPageActions(WebDriver driver) {
        this.locators = new LoginPageLocators();
        this.actions = new CommonActions(driver);
    }

    public void loginWith(String u, String p) {
        actions.type(locators.getUsernameField(), u);
        actions.type(locators.getPasswordField(), p);
        actions.safeClick(locators.getLoginButton());
    }

    public void loginFromConfig() {
        loginWith(ConfigManager.get("adminUsername"), ConfigManager.get("adminPassword"));
    }

    public boolean isLoginSuccessful() {
        return actions.isDisplayed(locators.getStoreMenuButton());
    }
}
