package com.curahealth.pages;

import com.curahealth.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By makeAppointmentButton = By.id("btn-make-appointment");
    private final By menuButton = By.id("menu-toggle");
    private final By logoutLink = By.cssSelector("a[href='authenticate.php?logout']");
    private final By historyLink = By.cssSelector("a[href='history.php#history']");
    private final By profileLink = By.cssSelector("a[href='profile.php#profile']");
    private final By appointmentLink = By.cssSelector("a[href='appointment.php#appointment']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickMakeAppointment() {
        click(makeAppointmentButton);
    }

    public void openAppointmentFromMenu() {
        click(menuButton);
        jsClick(appointmentLink);
    }

    public void logout() {
        click(menuButton);
        jsClick(logoutLink);
    }

    public void openHistory() {
        click(menuButton);
        jsClick(historyLink);
    }

    public void openProfile() {
        click(menuButton);
        jsClick(profileLink);
    }

    public boolean isMakeAppointmentVisible() {
        return isDisplayed(makeAppointmentButton);
    }
}