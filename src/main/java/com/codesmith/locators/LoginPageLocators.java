
package com.codesmith.locators;

import org.openqa.selenium.By;

public class LoginPageLocators {
    private By usernameField = By.xpath("//input[@id=\"email\"]");
    private By passwordField = By.xpath("//input[@id=\"passwords\"]");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By storeMenuButton = By.xpath("//*[text()='Property Groups']");

    public By getUsernameField() {
        return usernameField;
    }

    public By getPasswordField() {
        return passwordField;
    }

    public By getLoginButton() {
        return loginButton;
    }

    public By getStoreMenuButton() {
        return storeMenuButton;
    }
}
