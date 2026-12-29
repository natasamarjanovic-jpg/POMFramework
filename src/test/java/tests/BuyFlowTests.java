package tests;

import org.junit.Assert;
import org.junit.Test;
import pages.*;

import java.sql.Driver;
import java.time.Duration;

public class BuyFlowTests extends BaseTest {

    HomePage homePage = new HomePage(driver, Duration.ofSeconds(10));
    LogInPage logInPage = new LogInPage(driver, Duration.ofSeconds(10));
    MyAccountPage myAccountPage = new MyAccountPage(driver, Duration.ofSeconds(10));
    SearchResultsPage searchResultsPage = new SearchResultsPage(driver, Duration.ofSeconds(10));
    ProductPage productPage = new ProductPage(driver, Duration.ofSeconds(10));
    CheckOutPage checkOutPage = new CheckOutPage(driver, Duration.ofSeconds(10));

    @Test
    public void buyflow() {
        homePage.clickSignInButton();
        logInPage.validLogInAction();
        myAccountPage.searchProduct();
        searchResultsPage.clickOnChosenProduct();
        productPage.clickAddToCartButton();
        productPage.clickCartButton();
        productPage.clickProceedToCheckoutButton();
        checkOutPage.fillCheckoutForm();
        Assert.assertTrue(checkOutPage.errorMessageIsDisplayed());
    }

}
