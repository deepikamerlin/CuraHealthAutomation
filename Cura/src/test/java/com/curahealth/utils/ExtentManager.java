package com.curahealth.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtentManager {
    private static ExtentReports extentReports;

    public static ExtentReports getExtentReports() {
        if (extentReports == null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            ExtentSparkReporter reporter = new ExtentSparkReporter("reports/CURA_Report_" + timestamp + ".html");

            extentReports = new ExtentReports();
            extentReports.attachReporter(reporter);
            extentReports.setSystemInfo("Project", "CURA Healthcare Automation");
            extentReports.setSystemInfo("Framework", "Selenium Java TestNG POM");
        }

        return extentReports;
    }
}
