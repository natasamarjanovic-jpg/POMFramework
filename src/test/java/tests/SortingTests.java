package tests;

import pages.*;

import java.time.Duration;

import static tests.BaseTest.driver;

public class SortingTests {

    LogInPage logInPage = new LogInPage(driver, Duration.ofSeconds(10));
    HomePage homePage = new HomePage(driver, Duration.ofSeconds(10));
    CheckOutPage checkOutCompletePage = new CheckOutPage(driver, Duration.ofSeconds(10));
    SearchResultsPage checkOutOverviewPage = new SearchResultsPage(driver, Duration.ofSeconds(10));
    ProductPage checkOutUsersInfoPage = new ProductPage(driver, Duration.ofSeconds(10));
    MyAccountPage myAccountPage = new MyAccountPage(driver, Duration.ofSeconds(10));















}
