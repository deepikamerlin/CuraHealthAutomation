package com.curahealth.pages;

import com.curahealth.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AppointmentPage extends BasePage {
    private final By facilityDropdown = By.id("combo_facility");
    private final By readmissionCheckbox = By.id("chk_hospotal_readmission");
    private final By medicareRadio = By.id("radio_program_medicare");
    private final By medicaidRadio = By.id("radio_program_medicaid");
    private final By noneRadio = By.id("radio_program_none");
    private final By visitDateInput = By.id("txt_visit_date");
    private final By commentInput = By.id("txt_comment");
    private final By bookAppointmentButton = By.id("btn-book-appointment");

    public AppointmentPage(WebDriver driver) {
        super(driver);
    }

    public void selectFacility(String facility) {
        selectByVisibleText(facilityDropdown, facility);
    }

    public void setReadmission(boolean required) {
        boolean selected = waitForElement(readmissionCheckbox).isSelected();
        if (required != selected) {
            click(readmissionCheckbox);
        }
    }

    public void selectProgram(String program) {
        switch (program.toLowerCase()) {
            case "medicare":
                click(medicareRadio);
                break;
            case "medicaid":
                click(medicaidRadio);
                break;
            case "none":
                click(noneRadio);
                break;
            default:
                throw new RuntimeException("Invalid healthcare program: " + program);
        }
    }

    public void enterVisitDate(String date) {
        setDateUsingJavaScript(visitDateInput, date);
    }

    public void enterComment(String comment) {
        type(commentInput, comment);
    }

    public void bookAppointment(String facility, boolean readmission, String program, String date, String comment) {
        selectFacility(facility);
        setReadmission(readmission);
        selectProgram(program);
        enterVisitDate(date);
        enterComment(comment);
        click(bookAppointmentButton);
    }

    public void submitWithoutDate(String facility, String comment) {
        selectFacility(facility);
        enterComment(comment);
        click(bookAppointmentButton);
    }

    public String getVisitDateValue() {
        return waitForElement(visitDateInput).getAttribute("value");
    }

    public String getCommentValue() {
        return waitForElement(commentInput).getAttribute("value");
    }

    public boolean isAppointmentPageDisplayed() {
        return isDisplayed(bookAppointmentButton);
    }
}