package com.curahealth.tests;

import com.curahealth.base.BaseTest;
import com.curahealth.pages.*;
import com.curahealth.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppointmentHistoryTest extends BaseTest {

    private void login() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));
    }

    @Test
    public void verifyHistoryPageLoadsAfterLogin() {
        login();

        HomePage homePage = new HomePage(driver);
        homePage.openHistory();

        HistoryPage historyPage = new HistoryPage(driver);
        Assert.assertTrue(historyPage.isHistoryPageDisplayed());
    }

    @Test
    public void verifyRecentlyBookedAppointmentAppearsInHistory() {
        login();

        AppointmentPage appointmentPage = new AppointmentPage(driver);
        appointmentPage.bookAppointment(
                "Seoul CURA Healthcare Center",
                false,
                "None",
                "28/06/2026",
                "History verification appointment"
        );

        HomePage homePage = new HomePage(driver);
        homePage.openHistory();

        HistoryPage historyPage = new HistoryPage(driver);
        Assert.assertTrue(historyPage.containsAppointment("Seoul CURA Healthcare Center", "28/06/2026"));
    }

    @Test
    public void verifyHistoryPageShowsExpectedLabels() {
        login();

        HomePage homePage = new HomePage(driver);
        homePage.openHistory();

        HistoryPage historyPage = new HistoryPage(driver);
        Assert.assertTrue(historyPage.hasExpectedLabels());
    }
}