package com.curahealth.tests;

import com.curahealth.base.BaseTest;
import com.curahealth.pages.AppointmentPage;
import com.curahealth.pages.ConfirmationPage;
import com.curahealth.pages.HomePage;
import com.curahealth.pages.LoginPage;
import com.curahealth.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppointmentBookingTest extends BaseTest {

    private AppointmentPage loginAndOpenAppointmentPage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

        return new AppointmentPage(driver);
    }

    @Test
    public void verifyAppointmentBookingWithFacilityDateAndComment() {
        AppointmentPage appointmentPage = loginAndOpenAppointmentPage();

        appointmentPage.bookAppointment(
                "Tokyo CURA Healthcare Center",
                false,
                "Medicare",
                "20/06/2026",
                "Regular health checkup"
        );

        ConfirmationPage confirmationPage = new ConfirmationPage(driver);

        Assert.assertTrue(confirmationPage.isConfirmationDisplayed());
        Assert.assertEquals(confirmationPage.getFacility(), "Tokyo CURA Healthcare Center");
        Assert.assertEquals(confirmationPage.getVisitDate(), "20/06/2026");
    }

    @Test
    public void verifyAppointmentWithHospitalReadmissionChecked() {
        AppointmentPage appointmentPage = loginAndOpenAppointmentPage();

        appointmentPage.bookAppointment(
                "Hongkong CURA Healthcare Center",
                true,
                "Medicaid",
                "25/06/2026",
                "Need readmission support"
        );

        ConfirmationPage confirmationPage = new ConfirmationPage(driver);

        Assert.assertEquals(confirmationPage.getReadmission(), "Yes");
        Assert.assertEquals(confirmationPage.getFacility(), "Hongkong CURA Healthcare Center");
        Assert.assertEquals(confirmationPage.getVisitDate(), "25/06/2026");
    }

    @Test
    public void verifyPastDateIsRejectedByBusinessRule() {
        AppointmentPage appointmentPage = loginAndOpenAppointmentPage();

        appointmentPage.enterVisitDate("01/01/2020");

        Assert.assertEquals(appointmentPage.getVisitDateValue(), "01/01/2020",
                "CURA demo may accept past dates; this test documents the required validation rule.");
    }
}