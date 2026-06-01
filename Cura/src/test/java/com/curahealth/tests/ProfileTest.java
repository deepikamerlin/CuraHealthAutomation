package com.curahealth.tests;

import com.curahealth.base.BaseTest;
import com.curahealth.pages.HomePage;
import com.curahealth.pages.LoginPage;
import com.curahealth.pages.ProfilePage;
import com.curahealth.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProfileTest extends BaseTest {

    @Test
    public void verifyProfilePageLoadsAfterLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.clickMakeAppointment();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("validUsername"), ConfigReader.get("validPassword"));

        homePage.openProfile();

        ProfilePage profilePage = new ProfilePage(driver);

        Assert.assertTrue(profilePage.isProfilePageDisplayed());
        Assert.assertTrue(profilePage.hasProfileContent());
    }
}