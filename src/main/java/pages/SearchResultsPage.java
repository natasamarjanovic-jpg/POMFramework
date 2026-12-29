package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class SearchResultsPage extends BasePage {

    private By chosenProduct = By.xpath("//span[@class=\"product-image-container product-image-container-266189\"]");

    public SearchResultsPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void clickOnChosenProduct(){
        click(chosenProduct);
    }








}
