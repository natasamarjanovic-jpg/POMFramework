package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class CheckOutPage extends BasePage {

    private By firstNameInputField = By.xpath("//input[@id=\"WXRQAJM\"]");
    private By lastNameInputField = By.xpath("//input[@id=\"NX5PY3J\"]");
    private By streetNameInputField = By.xpath("//input[@id=\"QX5CKG4\"]");
    private By houseNumberInputField = By.xpath("//input[@id=\"U1H82QT\"]");
    private By phoneNumberInputField = By.xpath("//input[@id=\"MBQH6WT\"]");
    private By orderButton = By.xpath("//button[@class=\"action primary checkout amasty\"]");
    private By errorMessage = By.xpath("//h1[@id=\"modal-title-19\"]");

    public CheckOutPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void fillCheckoutForm() {
        type(firstNameInputField, "Jovana");
        type(lastNameInputField, "Jovanovic");
        type(streetNameInputField, "");
        type(houseNumberInputField, "58");
        type(phoneNumberInputField, "1234");
        click(orderButton);
    }

    public boolean errorMessageIsDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }


}
