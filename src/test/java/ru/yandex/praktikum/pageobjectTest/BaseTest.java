package ru.yandex.praktikum.pageobjectTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import ru.yandex.praktikum.pageobject.HomePage;

import java.util.concurrent.TimeUnit;

public abstract class BaseTest {
    protected WebDriver driver;
    protected HomePage homePage;

    protected static final String BROWSER_CHROME = "chrome";
    protected static final String BROWSER_FIREFOX = "firefox";
    protected static final String BASE_URL = "https://qa-scooter.praktikum-services.ru/";
    @Before
    public void setUp() {
        String browser = System.getProperty("browser", BROWSER_CHROME);
        setUpBrowser(browser);
    }
    protected void setUpBrowser(String browser) {
        switch (browser.toLowerCase()) {
            case BROWSER_CHROME:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case BROWSER_FIREFOX:
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookiesIfPresent();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
