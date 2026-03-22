package com.demoblaze.tests;

import com.automationexercise.drivers.GUIDriver;
import com.automationexercise.pages.HomePage;
import com.automationexercise.utils.actions.BrowserActions;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
   protected WebDriver webDriver ;
    GUIDriver guiDriver ;
    BrowserActions browserActions ;


    @BeforeMethod
    public void setUp()
{
    guiDriver = new GUIDriver("edge");
    webDriver = guiDriver.get();
    browserActions = new BrowserActions(webDriver);
    browserActions.maximizeWindow();
    browserActions.navigateTo("https://www.demoblaze.com/");

}
@AfterMethod
    public void tearDown(){
    guiDriver.quitDriver();
}
}
