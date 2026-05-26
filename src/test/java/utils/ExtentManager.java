package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extentReports;

    public static ExtentReports getReportObject() {

        String path = "reports/index.html";

        ExtentSparkReporter reporter =
                new ExtentSparkReporter(path);

        reporter.config().setReportName("SweetCart Report");

        reporter.config().setDocumentTitle("Automation Results");

        extentReports = new ExtentReports();

        extentReports.attachReporter(reporter);

        return extentReports;
    }
}