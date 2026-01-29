package ui_tests;

import dto.User;
import manager.ApplicationManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.PopUpPage;
import pages.RegistrationPage;

import java.util.Random;
import static utils.UserFactory.*;


public class RegistrationTests extends ApplicationManager {
    RegistrationPage registrationPage;

    @BeforeMethod
    public void goToRegistrationPage() {
        new HomePage(getDriver()).clickBtnSignUp();
        registrationPage = new RegistrationPage(getDriver());
    }

    @Test
    public void registrationPositiveTest() {
        int i = new Random().nextInt(1000);
        User user = User.builder()
                .firstName("UUU")
                .lastName("PPP")
                .email("lmkjiu"+i+"@defrt.bhy")
                .password("Pqwerty453!")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(new PopUpPage(getDriver())
                .isTextInPopUpMessagePresent("You are logged in success"));
    }

    @Test
    public void registrationPositiveTest_WithFaker() {
        User user = positiveUser();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(new PopUpPage(getDriver())
                .isTextInPopUpMessagePresent("You are logged in success"));
    }

    @Test
    public void registrationNegativeTest_InvalidEmail_EmptyPassword() {
        SoftAssert softAssert = new SoftAssert();

        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john.doe.gmail.com")
                .password("")
                .build();

        HomePage homePage = new HomePage(getDriver());
        homePage.clickBtnSignUp();

        RegistrationPage regPage = new RegistrationPage(getDriver());
        regPage.typeRegistrationForm(user);
        regPage.clickBtnYalla();

        softAssert.assertTrue(regPage.isTextInErrorPresent("Wrong email format"),
                "validate field email");
        softAssert.assertTrue(regPage.isTextInErrorPresent("Password is required"),
                "validate field password");
        softAssert.assertAll();
    }

    @Test
    public void registrationNegativeTest_EmptyEmail_WrongPassword() {
        SoftAssert softAssert = new SoftAssert();

        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("")
                .password("Password123")
                .build();

        HomePage homePage = new HomePage(getDriver());
        homePage.clickBtnSignUp();

        RegistrationPage regPage = new RegistrationPage(getDriver());
        regPage.typeRegistrationForm(user);
        regPage.clickBtnYalla();

        softAssert.assertTrue(
                regPage.isTextInErrorPresent("Email is required"),
                "validate field email"
        );

        softAssert.assertTrue(
                regPage.isTextInErrorPresent("Password must contain"),
                "validate field password"
        );
        softAssert.assertAll();
    }


    /* Tried to use the Terms of Use checkbox, but eventually understood that there are no popups
    @Test
    public void registrationNegativeTest_WrongPassword_NoCheckbox() {
        SoftAssert softAssert = new SoftAssert();

        User user = User.builder()
                .firstName("John")
                .lastName("Doe")
                .email("john" + System.currentTimeMillis() + "@mail.com")
                .password("Password123")
                .build();

        HomePage homePage = new HomePage(getDriver());
        homePage.clickBtnSignUp();

        RegistrationPage regPage = new RegistrationPage(getDriver());
        regPage.typeRegistrationForm(user);
        regPage.clickCheckBox();
        regPage.clickBtnYalla();

        PopUpPage popUpPage = new PopUpPage(getDriver());
        softAssert.assertTrue(
                popUpPage.isTextInPopUpMessagePresent("Password must contain 1 uppercase letter, 1 lowercase letter, 1 number and one special symbol of [@$#^&*!]"),
                "validate field password"
        );
        softAssert.assertTrue(
                popUpPage.isTextInPopUpMessagePresent("Accept The Terms of Use"),
                "should be a popup hinting to click the checkbox but nothing's there"
        );

        softAssert.assertAll();
    }*/


}
