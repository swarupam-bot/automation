
package com.codesmith.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class CommonActions {
    private WebDriver driver;
    private WaitUtils waitUtils;

    public CommonActions(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void click(org.openqa.selenium.By locator) {
        org.openqa.selenium.WebElement el = waitUtils.waitForClickable(locator);
        el.click();
    }

    public void safeClick(org.openqa.selenium.By locator) {
        try {
            click(locator);
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(locator));
        }
    }

    public void type(org.openqa.selenium.By locator, String text) {
        org.openqa.selenium.WebElement el = waitUtils.waitForVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    public String getText(org.openqa.selenium.By locator) {
        return waitUtils.waitForVisible(locator).getText();
    }

    public boolean isDisplayed(org.openqa.selenium.By locator) {
        try {
            return waitUtils.waitForVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectByVisibleText(org.openqa.selenium.By locator, String text) {
        org.openqa.selenium.WebElement el = waitUtils.waitForVisible(locator);
        new Select(el).selectByVisibleText(text);
    }

    public void scrollIntoView(org.openqa.selenium.By locator) {
        org.openqa.selenium.WebElement el = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
    }
}
