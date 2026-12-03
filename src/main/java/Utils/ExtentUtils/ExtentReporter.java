package Utils.ExtentUtils;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporter {
    ExtentReports extent;
    public ExtentReports getExtentReport() {

        extent = new ExtentReports();
        ExtentSparkReporter html = new ExtentSparkReporter("test-output/Report.html");
        extent.attachReporter(html);
        return extent;

    }
    public void flushReport(){
        extent.flush();
    }
}
