package com.curahealth.tests;

import com.curahealth.base.BaseTest;
import com.curahealth.pages.AppointmentPage;
import com.curahealth.pages.HomePage;
import com.curahealth.pages.LoginPage;
import com.curahealth.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormValidationTest extends BaseTest {

    private AppointmentPage loginAndOpenAppointmentPage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

        return new AppointmentPage(driver);
    }

    @Test
    public void verifyAppointmentCannotBeSubmittedWithEmptyDate() {
        AppointmentPage appointmentPage = loginAndOpenAppointmentPage();

        appointmentPage.submitWithoutDate(
                "Tokyo CURA Healthcare Center",
                "Trying to submit without date"
        );

        Assert.assertTrue(appointmentPage.isAppointmentPageDisplayed());
    }

    @Test
    public void verifyLoginWithEmptyUsernameAndPasswordShowsValidation() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.submitEmptyLogin();

        Assert.assertTrue(loginPage.getErrorMessage().contains("Login failed"));
    }

    @Test
    public void verifyCommentFieldAcceptsLongTextWithoutTruncation() {
        AppointmentPage appointmentPage = loginAndOpenAppointmentPage();

        String longComment = "This is a long appointment comment created to verify that the comment field accepts extended patient notes without truncating the entered text.";

        appointmentPage.enterComment(longComment);

        Assert.assertEquals(appointmentPage.getCommentValue(), longComment);
    }
}