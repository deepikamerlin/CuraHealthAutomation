package com.curahealth.pages;

import com.curahealth.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HistoryPage extends BasePage {
    private final By heading = By.tagName("h2");
    private final By historySection = By.id("history");

    public HistoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isHistoryPageDisplayed() {
        return getText(heading).equalsIgnoreCase("History");
    }

    public boolean containsAppointment(String facility, String date) {
        String historyText = getText(historySection);
        return historyText.contains(facility) && historyText.contains(date);
    }

    public boolean hasExpectedLabels() {
        String historyText = getText(historySection);
        return historyText.contains("No appointment")
                || historyText.contains("Facility")
                || historyText.contains("Visit Date")
                || historyText.contains("Comment");
    }

    public boolean isDateDisplayedBefore(String newerDate, String olderDate) {
        String historyText = getText(historySection);
        return historyText.indexOf(newerDate) < historyText.indexOf(olderDate);
    }
}