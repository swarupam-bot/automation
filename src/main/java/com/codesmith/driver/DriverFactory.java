
package com.codesmith.driver;

import com.codesmith.utils.ConfigManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {
    private static ThreadLocal<WebDriver> webDriver = new ThreadLocal<>();
    private static ThreadLocal<AppiumDriver> mobileDriver = new ThreadLocal<>();

    public static void init(String platform) {
        if (platform == null) platform = ConfigManager.get("platform");
        if (platform.equalsIgnoreCase("web")) initWeb();
        else if (platform.equalsIgnoreCase("android")) initAndroid();
        else if (platform.equalsIgnoreCase("ios")) initIOS();
        else throw new RuntimeException("Unsupported platform: " + platform);
    }

    private static void initWeb() {
        String browser = ConfigManager.get("browser", "chrome");
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions opts = new ChromeOptions();
            opts.addArguments("--remote-allow-origins=*");
            webDriver.set(new ChromeDriver(opts));
        } else {
            WebDriverManager.firefoxdriver().setup();
            webDriver.set(new FirefoxDriver(new FirefoxOptions()));
        }
        webDriver.get().manage().window().maximize();
    }

    private static void initAndroid() {
        UiAutomator2Options o = new UiAutomator2Options();
        o.setDeviceName(ConfigManager.get("android.deviceName", "Android Emulator"));
        o.setApp(System.getProperty("user.dir") + "/apps/android-app.apk");
        try {
            mobileDriver.set(new AppiumDriver(new URL(ConfigManager.get("appium.server", "http://127.0.0.1:4723/wd/hub")), o));
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void initIOS() {
        XCUITestOptions o = new XCUITestOptions();
        o.setDeviceName(ConfigManager.get("ios.deviceName", "iPhone Simulator"));
        o.setApp(System.getProperty("user.dir") + "/apps/ios-app.app");
        try {
            mobileDriver.set(new AppiumDriver(new URL(ConfigManager.get("appium.server", "http://127.0.0.1:4723/wd/hub")), o));
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public static WebDriver getWebDriver() {
        return webDriver.get();
    }

    public static AppiumDriver getMobileDriver() {
        return mobileDriver.get();
    }

    public static Object getDriver() {
        if (webDriver.get() != null) return webDriver.get();
        return mobileDriver.get();
    }

    public static void quitAll() {
        if (webDriver.get() != null) {
            webDriver.get().quit();
            webDriver.remove();
        }
        if (mobileDriver.get() != null) {
            mobileDriver.get().quit();
            mobileDriver.remove();
        }
    }
}
