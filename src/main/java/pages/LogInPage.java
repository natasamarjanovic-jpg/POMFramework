package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LogInPage extends BasePage {

    private By emailInputField = By.id("email");
    private By passwordInputField = By.name("login[password]");
    private By loginBtn = By.xpath("//button[@class=\"action login primary\"]");
    private By errorMsg = By.xpath("//div[@class=\"message-error error message\"]");

    public LogInPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void validLogInAction(){
        type(emailInputField, "tasha.marjanovic@gmail.com");
        driver.findElement(passwordInputField).sendKeys("wTRgwCSZ+p6MPX#");
        click(loginBtn);
    }

    public void logInAction(String enterEmail, String enterPassword){
        type(emailInputField, enterEmail);
        driver.findElement(passwordInputField).sendKeys(enterPassword);
        click(loginBtn);
    }






}
