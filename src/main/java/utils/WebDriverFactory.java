package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeDriverService;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class WebDriverFactory {

    //private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static WebDriver createInstance(String browser, String gridUrl) throws MalformedURLException {

        if(gridUrl!= null && !gridUrl.isEmpty()){
            DesiredCapabilities capabilities = new DesiredCapabilities();
            switch (browser.toLowerCase()){
                case "chrome":
                    capabilities.setBrowserName("chrome");
                    break;
                case "firefox":
                    capabilities.setBrowserName("firefox");
                    break;
                case "edge":
                    capabilities.setBrowserName("edge");
                default:
                    capabilities.setBrowserName("chrome");
            }
            return new RemoteWebDriver(new URL(gridUrl), capabilities);
        }
        else {
            switch (browser.toLowerCase()){
                case "chrome":
                    WebDriverManager.chromedriver().setup(); // this line - downloads the correct chromeDriver(); set the system property but does ot create the webdriver instance
                                        // WebDriverManager.chromedriver().create(); returns the ready to use webdriver instance.
                    ChromeOptions co = new ChromeOptions();
                    //major chomeoptions will be
                    co.setAcceptInsecureCerts(true);
                    co.addArguments("--incognito");
                    co.addArguments("--disable-extensions"); //prevents random extensions interference
                    co.addArguments("--start-maximized");
                    co.addArguments("--disable-notifications"); // Stops browser pop-ups
                    //co.addArguments("--headless=new"); if execute in headless mode
                    return new ChromeDriver(co);
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions fo = new FirefoxOptions();
                    return new FirefoxDriver(fo);
                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    return new EdgeDriver(edgeOptions);
                default:
                    WebDriverManager.chromedriver().setup();
                    return new ChromeDriver();
            }
        }
    }
}
