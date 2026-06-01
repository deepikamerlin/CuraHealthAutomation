package com.curahealth.pages;

import com.curahealth.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage extends BasePage {
    private final By confirmationHeading = By.tagName("h2");
    private final By facility = By.id("facility");
    private final By readmission = By.id("hospital_readmission");
    private final By program = By.id("program");
    private final By visitDate = By.id("visit_date");
    private final By comment = By.id("comment");
    private final By goToHomepageButton = By.linkText("Go to Homepage");

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isConfirmationDisplayed() {
        return getText(confirmationHeading).equalsIgnoreCase("Appointment Confirmation");
    }

    public String getFacility() {
        return getText(facility);
    }

    public String getReadmission() {
        return getText(readmission);
    }

    public String getProgram() {
        return getText(program);
    }

    public String getVisitDate() {
        return getText(visitDate);
    }

    public String getComment() {
        return getText(comment);
    }

    public void goToHomepage() {
        click(goToHomepageButton);
    }
}