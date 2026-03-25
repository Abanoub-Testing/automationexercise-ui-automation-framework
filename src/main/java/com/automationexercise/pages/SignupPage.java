package com.automationexercise.pages;

import com.automationexercise.utils.actions.AlertActions;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SignupPage extends BasePage {

    public SignupPage(WebDriver webDriver) {
        super(webDriver);
    }

    private final By signUpButton = By.id("signin2");
    private final By userNameField = By.id("sign-username");
    private final By passwordField = By.id("sign-password");
    private final By signupSubmitButton = By.xpath("//button[@onclick=\"register()\"]");
    private final By closeButton = By.xpath("//div[@id='signInModal']//button[text()='Close']");


    public void clickSignUpButton() {
        elementActions.click(signUpButton);
    }

    public void validSignUp (String userName , String password)
    {
        elementActions.type(userNameField, userName);
        elementActions.type(passwordField, password);
        elementActions.click(signupSubmitButton);

    }
    public void pressOkAfterSignup ()
    {
        alertActions.acceptAlert();
    }

    //Assertions
    public void assertFillOutMSG ()
    {
        Assert.assertTrue(alertActions.getAlertText().contains("Please fill out Username and Password."),
                "Alert text does not contain expected message 'Please fill out Username and Password.'");

    }
    public void assertExistingUserNameAlert () {
        Assert.assertTrue(alertActions.getAlertText().contains("This user already exist."),
                "Alert text does not contain expected message 'This user already exist.'");
    }

    public void assertValidSignUp ()
    {
       Assert.assertTrue(alertActions.getAlertText().contains("Sign up successful."),
               "Alert text does not contain expected message 'Sign up successful.'");



    }



    public void assertUserNameFieldIsDisplayed() {
        Assert.assertTrue(
                elementActions.isDisplayed(userNameField),
                "Username field is not visible"
        );
    }
    public void assertPasswordFieldIsDisplayed() {
        Assert.assertTrue(
                elementActions.isDisplayed(passwordField),
                "Password field is not visible"
        );
    }
    public void assertSignupButtonIsDisplayed ()
    {
       Assert.assertTrue(
               elementActions.isDisplayed(signupSubmitButton),
               "Signup submit button is not visible"
       );


    }
    public void assertCloseButtonIsDisplayed ()
    {
        Assert.assertTrue(
                elementActions.isDisplayed(closeButton),
                "Close button is not visible"
        );
}
}
