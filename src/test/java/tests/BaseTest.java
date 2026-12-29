package tests;

import org.junit.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.BasePage;
import pages.LogInPage;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class BaseTest {
    protected static WebDriver driver;
    protected static BasePage basePage;

    @BeforeClass
    public static void beforeAll() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--guest");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
//        max time to wait for a page load
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
//        max time for asynchronous JS run
        basePage = new BasePage(driver, Duration.ofSeconds(10));
    }
//    Chrome se preko ChromeOptions pokreće u gost režimu (--guest),
//    a u tom režimu Google password manager ne radi,
//    pa se posle logovanja sa validnim podacima ne pojavljuje prozor „Change your password“.

    @Before
    public void beforeEach() {
        driver.manage().deleteAllCookies();
        basePage.navigateTo("https://www.tehnomanija.rs/");
    }

    @After
    public void afterEach() {

    }

    @AfterClass
    public static void afterAll() {
        driver.quit();
    }
}

