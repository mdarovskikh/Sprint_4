package ru.yandex.praktikum.pageobjectTest;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.praktikum.pageobjectTest.BaseTest;
import ru.yandex.praktikum.pageobject.OrderPage;

@RunWith(Parameterized.class)
public class OrderTests extends BaseTest {

    private final String name;
    private final String surname;
    private final String address;
    private final String metroStation;
    private final String phoneNumber;
    private final String deliveryDate;
    private final String rentalPeriod;
    private final String color;
    private final String buttonLocation;

    public OrderTests(String name, String surname, String address, String metroStation,
                      String phoneNumber, String deliveryDate, String rentalPeriod,
                      String color, String buttonLocation) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phoneNumber = phoneNumber;
        this.deliveryDate = deliveryDate;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
        this.buttonLocation = buttonLocation;
    }

    @Parameterized.Parameters(name = "Заказ через {8} кнопку для {0} {1}")
    public static Object[][] getOrderData() {
        return new Object[][]{
                {"Иван", "Петров", "ул. Красная, 1", "Сокольники", "+79111111111",
                        "05.09.1999", "сутки", "черный", "top"},
                {"Мария", "Иванова", "пр. Мира, 2", "Цветной бульвар", "+79222222222",
                        "06.09.2001", "двое суток", "серый", "bottom"}
        };
    }

    @Test
    public void positiveOrderFlowTest() {
        if (buttonLocation.equals("top")) {
            homePage.clickTopOrderButton();
        } else {
            homePage.clickBottomOrderButton();
        }

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillPersonalInfo(name, surname, address, metroStation, phoneNumber);
        orderPage.clickNextButton();
        orderPage.fillOrderDetails(deliveryDate, rentalPeriod, color, "Тестовый заказ");
        orderPage.clickOrderButton();
        orderPage.confirmOrder();

        // Проверка, что заказ создан
        orderPage.isOrderCreated();
    }
}
