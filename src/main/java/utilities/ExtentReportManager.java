package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	 private static ExtentReports extent;

	    public static ExtentReports getExtentReport() {

	        if (extent == null) {
	            ExtentSparkReporter reporter =
	                new ExtentSparkReporter("reports/ExtentReport.html");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	        }
	        return extent;
	    }
}
