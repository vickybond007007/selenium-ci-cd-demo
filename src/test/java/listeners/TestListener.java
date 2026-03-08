package listeners;

import com.aventstack.extentreports.Status;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.DriverManager;



public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context){
        System.out.println("===Test suite started===");
        ExtentManager.initReports();
    }

    @Override
    public void onFinish(ITestContext context){
        System.out.println("===Test suite Finished===");
        ExtentManager.flushReports();
    }

    @Override
    public void onTestStart(ITestResult result){
        System.out.println("STARTING: " + result.getMethod().getMethodName());
        ExtentTestManager.startTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result){
        System.out.println("Passed : "+ result.getMethod().getMethodName());
        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result){
        System.out.println("FAILED : " + result.getMethod().getMethodName());
        ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());
        try{
            TakesScreenshot ts = (TakesScreenshot) DriverManager.getDriver();
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);

            ExtentTestManager.getTest().addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64),
                    "Failed Screenshot");
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){
        System.out.println("Skipped: " + result.getMethod().getMethodName());
        ExtentTestManager.getTest().log(Status.SKIP, "Test skipped");
    }
}
