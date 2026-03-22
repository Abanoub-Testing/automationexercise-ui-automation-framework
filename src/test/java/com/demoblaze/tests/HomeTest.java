package com.demoblaze.tests;

import com.automationexercise.pages.HomePage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest {

    private HomePage homePage;

    @BeforeMethod
    public void initPage() {
        homePage = new HomePage(webDriver);
    }

    @Test
    public void verifyHomePageURL() {
        homePage.assertHomePageURL();
    }

    @Test
    public void verifyAboutUsVisible() {
        homePage.assertAboutUsVisible();
    }

    @Test
    public void verifyGetInTouchVisible() {
        homePage.assertGetInTouchVisible();
    }

    @Test
    public void verifyAddressIsVisible() {
        homePage.assertAddressVisible();
    }

    @Test
    public void verifyEmailAddressIsVisible() {
        homePage.assertEmailAddressVisible();
    }

    @Test
    public void verifyPhoneSectionIsVisible() {
        homePage.assertPhoneSectionVisible();
    }

    @Test
    public void verifyLaptopSectionIsVisible() {
        homePage.assertLaptopSectionVisible();
    }

    @Test
    public void verifyMonitorsSectionIsVisible() {
        homePage.assertMonitorsSectionVisible();
    }
    @Test
    public void clickLogo()
    {
        homePage.assertHomeLogoVisible();
        homePage.clickOnHomePageLogo();
        homePage.assertHomePageURL();
    }
}