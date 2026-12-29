package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class MyAccountPage extends BasePage {

    private By whiteSearchField = By.xpath("//input[@class=\"amsearch-input\"]");

    public MyAccountPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void searchProduct () {
 driver.findElement(whiteSearchField).sendKeys("Xiaomi redmi note 17 pro", Keys.ENTER);
    }

}
