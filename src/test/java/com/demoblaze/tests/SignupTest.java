package com.demoblaze.tests;

import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.SignupPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    private SignupPage signupPage;
    @BeforeMethod
    public void initPage() {
        signupPage = new SignupPage(webDriver);
    }
    @Test
    public void verifySignupModalIsDisplayed ()
    {
        signupPage.clickSignUpButton();
        signupPage.assertUserNameFieldIsDisplayed();
        signupPage.assertPasswordFieldIsDisplayed();
        signupPage.assertSignupButtonIsDisplayed();
        signupPage.assertCloseButtonIsDisplayed();
    }
    @Test
    public void validateSignUpWithValidCredentials  ()
    {
        signupPage.clickSignUpButton();
       signupPage.validSignUp("beboz12112", "beboz1212");
       signupPage.assertValidSignUp();
       signupPage.pressOkAfterSignup();

    }
    @Test
    public void validateSignUpWithExistingUserName ()
    {
        signupPage.clickSignUpButton();
        signupPage.validSignUp("beboz12112", "beboz1212");
        signupPage.assertExistingUserNameAlert();
        signupPage.pressOkAfterSignup();

    }
    @Test
    public void validateSignUpWithSpecialCharactersInUserName () {
        signupPage.clickSignUpButton();
        signupPage.validSignUp("!@#$%$$@^&*()_+", "beboz1212");
        signupPage.assertValidSignUp();
        signupPage.pressOkAfterSignup();
    }
    @Test
    public void validateSignUpWithCharactersInPassword() {
        signupPage.clickSignUpButton();
        signupPage.validSignUp("kzaqwefas99", "beboz1212!@#$%$$@^&*()_+");
        signupPage.assertValidSignUp();
        signupPage.pressOkAfterSignup();
    }
    @Test
    public void validateSignUpWithEmptyUserName() {
        signupPage.clickSignUpButton();
        signupPage.validSignUp("", "beboz1212");
        signupPage.assertFillOutMSG();
        signupPage.pressOkAfterSignup();
    }
    @Test
    public void validateSignUpWithEmptyPassword ()
    {
        signupPage.clickSignUpButton();
        signupPage.validSignUp("beboz12112", "");
        signupPage.assertFillOutMSG();
        signupPage.pressOkAfterSignup();
    }



}
