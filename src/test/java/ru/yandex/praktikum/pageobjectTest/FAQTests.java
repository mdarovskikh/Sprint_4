package ru.yandex.praktikum.pageObjectTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import ru.yandex.praktikum.pageObject.HomePage;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FAQTests {

    private WebDriver driver;
    private HomePage homePage;

    private final int questionIndex;
    private final String expectedAnswer;

    public FAQTests(int questionIndex, String expectedAnswer) {
        this.questionIndex = questionIndex;
        this.expectedAnswer = expectedAnswer;
    }

    @Parameterized.Parameters(name = "Вопрос #{0}")
    public static Object[][] getFAQData() {
        return new Object[][]{
                // Вопрос 0
                {0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                // Вопрос 1
                {1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                // Вопрос 2
                {2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                // Вопрос 3
                {3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                // Вопрос 4
                {4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
                // Вопрос 5
                {5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                // Вопрос 6
                {6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},
                // Вопрос 7
                {7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."}
        };
    }

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        homePage.open();
        homePage.acceptCookiesIfPresent();
    }

    @Test
    public void faqAnswerShouldBeCorrect() {
        homePage.clickFaqButton(questionIndex);
        String actualAnswer = homePage.getFaqAnswerText(questionIndex);
        assertEquals("Ответ на вопрос №" + questionIndex + " не совпадает",
                expectedAnswer, actualAnswer);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
