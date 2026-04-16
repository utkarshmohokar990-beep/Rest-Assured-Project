package api.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class MyListener implements ITestListener {

    ExtentReports ER = ExtentReportManager.getextendreports();
    ExtentTest ET;
    
    
    @Override
    public void onTestStart(ITestResult result) {
        ET = ER.createTest(result.getName());
    }
    

    @Override
    public void onTestSuccess(ITestResult result) {
        ET.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ET.fail("Test Failed");
        ET.fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ET.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        ER.flush();
    }
}