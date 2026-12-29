package pages;

import org.openqa.selenium.By;
import com.github.javafaker.Faker;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class ProductPage extends BasePage {

    private By addToCartButton = By.xpath("//button[@class=\"action primary tocart\"]");
    private By cartButton = By.xpath("//a[@class=\"action showcart\"]");
    private By proceedToCheckoutButton = By.id("top-cart-btn-checkout");

    public ProductPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void clickAddToCartButton(){
    click(addToCartButton);    }

    public void clickCartButton(){
    click(cartButton);
    }

    public void clickProceedToCheckoutButton(){
        click(proceedToCheckoutButton);
    }
}
