package com.automationexercise.drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {

    private ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public GUIDriver(String browser)
    {
        Browser browserType = Browser.valueOf(browser.toUpperCase());

        AbstractDriver abstractDriver = browserType.getDriverFactory();

        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());

        driverThreadLocal.set(driver);
    }

    public WebDriver get() {
        return driverThreadLocal.get();
    }

    public void quitDriver() {
        driverThreadLocal.get().quit();
    }
}