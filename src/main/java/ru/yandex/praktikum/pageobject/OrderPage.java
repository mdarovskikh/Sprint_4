package ru.yandex.praktikum.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы для первого шага заказа
    // Поля ввода
    private By nameField = By.xpath("//input[@placeholder='* Имя']");
    private By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroStationField = By.xpath("//input[@placeholder='* Станция метро']");
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath("//button[text()='Далее']");

    // ===== Локаторы для второго шага заказа =====
    private By deliveryDateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriodField = By.className("Dropdown-placeholder");
    private By colorBlackCheckbox = By.id("black");
    private By colorGreyCheckbox = By.id("grey");
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");

    // Локаторы для модального окна
    private By confirmButton = By.xpath("//button[text()='Да']");
    private By successMessage = By.xpath("//div[contains(@class, 'Order_Modal')]//div[text()='Заказ оформлен']");

    // Конструктор
    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Методы для первого шага
    public void fillPersonalInfo(String name, String surname, String address,
                                 String metroStation, String phoneNumber) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);

        // Клик по полю метро и выбор станции
        driver.findElement(metroStationField).click();
        By metroOption = By.xpath("//div[contains(@class, 'Order_Text') and text()='" + metroStation + "']");
        wait.until(ExpectedConditions.elementToBeClickable(metroOption)).click();

        driver.findElement(phoneField).sendKeys(phoneNumber);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // Методы для второго шага
    public void fillOrderDetails(String deliveryDate, String rentalPeriod,
                                 String color, String comment) {
        // Дата доставки
        driver.findElement(deliveryDateField).sendKeys(deliveryDate);
        // Нажать Enter для подтверждения даты
        driver.findElement(deliveryDateField).submit();

        // Срок аренды (выпадающий список)
        driver.findElement(rentalPeriodField).click();
        By periodOption = By.xpath("//div[contains(@class, 'Dropdown-option') and text()='" + rentalPeriod + "']");
        wait.until(ExpectedConditions.elementToBeClickable(periodOption)).click();

        // Выбор цвета (черный/серый)
        if (color.equalsIgnoreCase("черный")) {
            driver.findElement(colorBlackCheckbox).click();
        } else if (color.equalsIgnoreCase("серый")) {
            driver.findElement(colorGreyCheckbox).click();
        }

        // Комментарий для курьера
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    public boolean isOrderCreated() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}