package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[text()='Login']")
    private WebElement loginBtnLocator;

    @FindBy(xpath = "//div[contains(@class,'rounded-lg')]//button")
    private WebElement bannerCloseBtnLocator;

    @FindBy(xpath = "//label[text()='Mobile Number']")
    private WebElement mobileNumberLocator;

    @FindBy(xpath = "//button[text()='Proceed Securely']")
    private WebElement proceedSecurelyCta;

    @FindBy(xpath = "//label[text()='Mobile Number']/preceding::input")
    private WebElement mobileNumberField;

    public void bannerClose(){
        bannerCloseBtnLocator.click();
    }

    public void login(){
        loginBtnLocator.click();
        mobileNumberField.sendKeys("8800250903");
        proceedSecurelyCta.click();
    }
}
