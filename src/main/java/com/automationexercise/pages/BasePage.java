package com.automationexercise.pages;
import com.automationexercise.utils.actions.AlertActions;
import com.automationexercise.utils.actions.BrowserActions;
import com.automationexercise.utils.actions.ElementActions;
import com.automationexercise.utils.actions.FrameActions;
import org.openqa.selenium.WebDriver;

public class BasePage {
   protected WebDriver webDriver;
    protected AlertActions alertActions;
    protected BrowserActions browserActions;
    protected ElementActions elementActions ;
    protected FrameActions frameActions ;

    public BasePage(WebDriver webDriver) {
        this.webDriver = webDriver;
        this.alertActions = new AlertActions(webDriver);
        this.browserActions = new BrowserActions(webDriver);
        this.elementActions = new ElementActions(webDriver);
        this.frameActions = new FrameActions(webDriver);
    }
}
