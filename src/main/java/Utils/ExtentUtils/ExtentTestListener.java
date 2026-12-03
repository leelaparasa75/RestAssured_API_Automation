package Utils.ExtentUtils;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;

public class ExtentTestListener implements ITestListener {
ExtentReporter reporter=new ExtentReporter();
ExtentReports extent;
ExtentTest test;

@Override
    public void onTestStart(ITestResult result){
    extent=reporter.getExtentReport();
    test=extent.createTest(result.getName());

}
    @Override
public void  onTestSuccess(ITestResult result){
    test.pass("Test is passed");
}
    @Override
public  void onTestFailure(ITestResult result){
    test.fail(result.getThrowable());
}
    @Override
public void onFinish(ITestContext context){
    reporter.flushReport();
    }
}
