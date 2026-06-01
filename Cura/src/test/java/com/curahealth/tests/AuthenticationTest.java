package com.curahealth.tests;

import com.curahealth.base.BaseTest;
import com.curahealth.pages.AppointmentPage;
import com.curahealth.pages.HomePage;
import com.curahealth.pages.LoginPage;
import com.curahealth.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AuthenticationTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {ConfigReader.get("validUsername"), ConfigReader.get("validPassword"), true},
                {ConfigReader.get("invalidUsername"), ConfigReader.get("invalidPassword"), false}
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginWithValidAndInvalidCredentials(String username, String password, boolean shouldLogin) {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if (shouldLogin) {
            AppointmentPage appointmentPage = new AppointmentPage(driver);
            Assert.assertTrue(appointmentPage.isAppointmentPageDisplayed());
        } else {
            Assert.assertTrue(loginPage.getErrorMessage().contains("Login failed"));
        }
    }

    @Test
    public void verifyLogoutNavigatesToHomePage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

        homePage.logout();

        Assert.assertTrue(homePage.isMakeAppointmentVisible());
    }
    @Test
    public void verifyProtectedPageRedirectsToLogin() {
        openConfiguredPath("protectedAppointmentPath");

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
    }

}