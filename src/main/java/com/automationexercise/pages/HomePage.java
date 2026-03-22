package com.automationexercise.pages;

import com.automationexercise.utils.actions.BrowserActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage extends BasePage {

    public HomePage(WebDriver webDriver) {
        super(webDriver);
    }

    private final By aboutUs = By.xpath("//*[@id='fotcont']/div[1]/div/div/h4/b");
    private final By getInTouch = By.xpath("//b[.='Get in Touch']");
    private final By address = By.xpath("//p[.='Address: 2390 El Camino Real']");
    private final By emailAddress = By.xpath("//p[contains(text(),'demo@blazemeter.com')]");

    private final By phoneSection = By.xpath("//a[@onclick=\"byCat('phone')\"]");
    private final By laptopsSection = By.xpath("//a[@onclick=\"byCat('notebook')\"]");
    private final By monitorsSection = By.xpath("//a[@onclick=\"byCat('monitor')\"]");
    private final By homeLogo = By.xpath("//a[@class='navbar-brand']");

    public void assertHomePageURL() {
        String actualURL = browserActions.getCurrentUrl();

        Assert.assertTrue(
                actualURL.contains("demoblaze.com"),
                "Home page URL is incorrect"
        );


    }


    public void clickOnHomePageLogo()
    {
        elementActions.click(homeLogo);

    }
public void assertHomeLogoVisible() {
        Assert.assertTrue(
                elementActions.isDisplayed(homeLogo),
                "Home logo is not visible"
        );
    }
    public void assertAboutUsVisible() {
        String actualText = elementActions.getText(aboutUs);

        Assert.assertEquals(
                actualText,
                "About Us",
                "About us section is not visible"
        );
    }

    public void assertGetInTouchVisible() {
        Assert.assertTrue(
                elementActions.isDisplayed(getInTouch),
                "Get in Touch section is not visible"
        );
    }

    public void assertAddressVisible() {
        Assert.assertTrue(
                elementActions.isDisplayed(address),
                "Address section is not visible"
        );
    }

    public void assertEmailAddressVisible() {
        Assert.assertTrue(
                elementActions.isDisplayed(emailAddress),
                "Email address section is not visible"
        );
    }

    public void assertPhoneSectionVisible() {
        Assert.assertTrue(
                elementActions.isDisplayed(phoneSection),
                "Phone section is not visible"
        );
    }

    public void assertLaptopSectionVisible() {
        Assert.assertTrue(
                elementActions.isDisplayed(laptopsSection),
                "Laptops section is not visible"
        );
    }

    public void assertMonitorsSectionVisible() {
        Assert.assertTrue(
                elementActions.isDisplayed(monitorsSection),
                "Monitors section is not visible"
        );
    }
}