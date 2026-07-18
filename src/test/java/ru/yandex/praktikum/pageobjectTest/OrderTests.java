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
import ru.yandex.praktikum.pageObject.OrderPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTests {

    private WebDriver driver;
    private HomePage homePage;
    private OrderPage orderPage;

    // Данные для заказа
    private final String name;
    private final String surname;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String deliveryDate;
    private final int rentalDays;
    private final String color;
    private final String comment;
    private final String buttonLocation; // "top" или "bottom"

    public OrderTests(String name, String surname, String address, String metroStation,
                      String phone, String deliveryDate, int rentalDays,
                      String color, String comment, String buttonLocation) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.deliveryDate = deliveryDate;
        this.rentalDays = rentalDays;
        this.color = color;
        this.comment = comment;
        this.buttonLocation = buttonLocation;
    }

    @Parameterized.Parameters(name = "Заказ {index}: {0} {1}, кнопка {9}")
    public static Object[][] getOrderData() {
        return new Object[][]{
                // Набор 1 для верхней кнопки
                // {0}     {1}       {2}           {3}            {4}          {5}   {6}  {7}     {8}                  {9}
                {"Иван", "Петров", "ул. Красная, 1", "Черкизовская", "+79991234567",
                        "15", 3, "black", "Позвоните за час", "top"},
                // Набор 2 — нижняя кнопка
                {"Мария", "Иванова", "пр. Мира, 5", "Сокольники", "+79876543210",
                        "20", 5, "grey", "Домофон не работает", "bottom"}
        };
    }

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        orderPage = new OrderPage(driver);
        homePage.open();
        homePage.acceptCookiesIfPresent();
    }

    @Test
    public void positiveOrderFlowTest() {
        // 1. Нажать кнопку "Заказать" (верхнюю или нижнюю)
        if (buttonLocation.equals("top")) {
            homePage.clickTopOrderButton();
        } else {
            homePage.clickBottomOrderButton();
        }

        // 2. Заполнить первую форму (Для кого самокат)
        orderPage.fillCustomerInfo(name, surname, address, metroStation, phone);
        orderPage.clickNextButton();

        // 3. Заполнить вторую форму (Про аренду)
        orderPage.fillRentalInfo(deliveryDate, rentalDays, color, comment);
        orderPage.clickFinalOrderButton();

        // 4. Подтвердить заказ в модальном окне
        orderPage.clickConfirmOrderButton();

        // 5. Проверить, что появилось сообщение об успешном создании заказа
        assertTrue("Сообщение об успешном заказе не появилось",
                orderPage.isOrderSuccessDisplayed());

        // Дополнительно можно проверить текст сообщения
        String successText = orderPage.getOrderSuccessText();
        assertTrue("Текст сообщения не содержит 'Заказ оформлен'",
                successText.contains("Заказ оформлен"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
