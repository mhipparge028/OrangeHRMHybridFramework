package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter("Reports/OrangeHRMReport.html");

            spark.config().setDocumentTitle("OrangeHRM Automation Report");
            spark.config().setReportName("Login Automation Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Your Name");
            extent.setSystemInfo("Browser", "Firefox");
            extent.setSystemInfo("Framework", "Selenium + TestNG");
        }

        return extent;
    }
}