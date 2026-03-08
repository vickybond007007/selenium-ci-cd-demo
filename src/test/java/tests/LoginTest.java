package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pages.LoginPage;

@Listeners(listeners.TestListener.class)
public class LoginTest extends BaseTest{

    //WebDriver driver = WebDriverManager.chromedriver().create();

    // By loginBtnLocator = By.xpath("//button[text()='Login']");
    // By bannerCloseBtnLocator = By.xpath("//div[contains(@class,'rounded-lg')]//button");
    // By mobileNumberLocator = By.xpath("//label[text()='Mobile Number']");
    // By proceedSecurelyCta = By.xpath("//button[text()='Proceed Securely']");

    //By mobileNumberField = By.xpath("//label[text()='Mobile Number']/preceding::input");
    @Test
    public void loginFlow(){
        driver.get("https://www.paytmmoney.com/");
        LoginPage loginPage = new LoginPage(driver);
       // driver.findElement(bannerCloseBtnLocator).click();
       // driver.findElement(loginBtnLocator).click();
       // driver.findElement(mobileNumberField).sendKeys("8800250903");
       // driver.findElement(proceedSecurelyCta).click();

        // **** After introducing page factory
        loginPage.bannerClose();
        loginPage.login();
    }

    @AfterTest
    public void afterTest(){
        driver.quit();
    }
}
