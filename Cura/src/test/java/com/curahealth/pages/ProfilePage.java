package com.curahealth.pages;

import com.curahealth.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {
    private final By heading = By.tagName("h2");
    private final By profileSection = By.id("profile");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public boolean isProfilePageDisplayed() {
        return getText(heading).equalsIgnoreCase("Profile");
    }

    public boolean hasProfileContent() {
        return isDisplayed(profileSection);
    }
}