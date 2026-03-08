package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.DriverManager;
import utils.WebDriverFactory;

import java.net.MalformedURLException;
import org.apache.logging.log4j.*;
//import java.util.lo
@Listeners(listeners.TestListener.class)
public class BaseTest {

    protected WebDriver driver;
    protected Logger log = LogManager.getLogger(this.getClass());

    @Parameters({"browser","gridUrl"})
    @BeforeTest(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser, @Optional("") String gridUrl) throws MalformedURLException {
        
        log.info("Starting test on browser: " + browser + ", grid: " + gridUrl);
        WebDriver driverInstance = WebDriverFactory.createInstance("chrome", "");
        String b = System.getProperty("browser") != null ? System.getProperty("browser") : browser;
        String g = System.getProperty("gridUrl") != null ? System.getProperty("gridUrl") : gridUrl;
        //g = "http://localhost:4444/wd/hub"; to run cases on selenium grid

        driver = WebDriverFactory.createInstance(b,g);

        DriverManager.setDriver(driver);
        driver.manage().window().maximize();
    }

    public WebDriver getDriver(){
        return driver;
    }

    @AfterMethod
    public void tearDown(){
        if(driver!=null){
            driver.quit();
            log.info("driver quit");
        }
    }
}
