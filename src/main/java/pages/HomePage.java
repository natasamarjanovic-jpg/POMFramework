package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class HomePage extends BasePage {

    private By signInButton = By.xpath("//li[@class=\"link authorization-link\"]");

    public HomePage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void clickSignInButton(){
        click(signInButton);
    }








}
