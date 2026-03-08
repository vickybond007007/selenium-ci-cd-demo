package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

// Manages the single ExtentReports instance.
public class ExtentManager {

    private static ExtentReports extent;

    public static void initReports(){
        if(extent == null){
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-reports.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
    }
    public static ExtentReports getReporter(){
        return extent;
    }

    public static void flushReports(){
        if(extent!=null){
            extent.flush();
        }
    }
}
