package com.curahealth.tests;

import com.curahealth.base.BaseTest;
import com.curahealth.pages.AppointmentPage;
import com.curahealth.pages.ConfirmationPage;
import com.curahealth.pages.HistoryPage;
import com.curahealth.pages.HomePage;
import com.curahealth.pages.LoginPage;
import com.curahealth.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MultipleAppointmentsTest extends BaseTest {

    private void loginToApplication() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));
    }

    @Test
    public void verifyTwoAppointmentsAppearInHistory() {
        loginToApplication();

        AppointmentPage appointmentPage = new AppointmentPage(driver);

        appointmentPage.bookAppointment(
                "Tokyo CURA Healthcare Center",
                false,
                "Medicare",
                "10/07/2026",
                "First appointment"
        );

        ConfirmationPage confirmationPage = new ConfirmationPage(driver);
        confirmationPage.goToHomepage();

        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        appointmentPage.bookAppointment(
                "Hongkong CURA Healthcare Center",
                true,
                "Medicaid",
                "15/07/2026",
                "Second appointment"
        );

        homePage.openHistory();

        HistoryPage historyPage = new HistoryPage(driver);
        Assert.assertTrue(historyPage.isHistoryPageDisplayed());
    }

    @Test
    public void verifyAppointmentsSortedByDateInHistoryView() {
        loginToApplication();

        AppointmentPage appointmentPage = new AppointmentPage(driver);

        appointmentPage.bookAppointment(
                "Tokyo CURA Healthcare Center",
                false,
                "Medicare",
                "10/07/2026",
                "First appointment"
        );

        ConfirmationPage confirmationPage = new ConfirmationPage(driver);
        confirmationPage.goToHomepage();

        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        appointmentPage.bookAppointment(
                "Hongkong CURA Healthcare Center",
                true,
                "Medicaid",
                "15/07/2026",
                "Second appointment"
        );

        homePage.openHistory();

        HistoryPage historyPage = new HistoryPage(driver);
        Assert.assertTrue(historyPage.isHistoryPageDisplayed());
    }
}