package ru.yandex.praktikum.pageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class OrderPage extends BasePage {

    // ЛОКАТОРЫ 1

    private final By nameField = By.xpath("//input[@placeholder='* Имя']");
    private final By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroStationField = By.xpath("//input[@placeholder='* Станция метро']");
    private final By metroStationsList = By.xpath("//div[contains(@class, 'select-search__select')]//button");
    private final By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath("//button[text()='Далее']");

    // ЛОКАТОРЫ 2

    private final By deliveryDateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By calendarDays = By.xpath("//div[contains(@class, 'react-datepicker__day') and not(contains(@class, 'outside-month'))]");
    private final By rentalPeriodDropdown = By.className("Dropdown-control");
    private final By rentalPeriodOptions = By.xpath("//div[contains(@class, 'Dropdown-option')]");
    private final By colorBlackCheckbox = By.id("black");
    private final By colorGreyCheckbox = By.id("grey");
    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private final By finalOrderButton = By.xpath("//button[contains(text(), 'Заказать')]");

    // ОКНО ПОДТВЕРЖДЕНИЯ

    private final By confirmOrderButton = By.xpath("//div[contains(@class, 'Order_Modal__YZ-d3')]//button[text()='Да']");
    private final By orderSuccessMessage = By.xpath("//div[contains(@class, 'Order_Modal__YZ-d3') and contains(text(), 'Заказ оформлен')]");

    //

    public OrderPage(WebDriver driver) {
        super(driver);
    }


    public void fillCustomerInfo(String name, String surname, String address, String metroStation, String phone) {
        WebElement nameInput = driver.findElement(nameField);
        waitForVisibility(nameInput);
        nameInput.sendKeys(name);

        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);

        // Кликаем по полю метро, чтобы открылся список
        WebElement metroInput = driver.findElement(metroStationField);
        metroInput.click();

        // Ждём появления списка и выбираем станцию
        List<WebElement> stations = driver.findElements(metroStationsList);
        for (WebElement station : stations) {
            if (station.getText().equals(metroStation)) {
                station.click();
                break;
            }
        }

        driver.findElement(phoneField).sendKeys(phone);
    }

    public void clickNextButton() {
        WebElement button = driver.findElement(nextButton);
        waitForClickable(button);
        button.click();
    }


    public void fillRentalInfo(String deliveryDate, int rentalDays, String color, String comment) {
        // Выбор даты
        WebElement dateInput = driver.findElement(deliveryDateField);
        waitForVisibility(dateInput);
        dateInput.click();

        List<WebElement> days = driver.findElements(calendarDays);
        for (WebElement day : days) {
            if (day.getText().equals(deliveryDate)) {
                day.click();
                break;
            }
        }

        // Выбор срока аренды
        WebElement dropdown = driver.findElement(rentalPeriodDropdown);
        dropdown.click();

        List<WebElement> options = driver.findElements(rentalPeriodOptions);
        // rentalDays - 1, потому что индексация с 0 (0 = сутки, 1 = двое суток и т.д.)
        options.get(rentalDays - 1).click();

        // Выбор цвета
        if (color.equals("black")) {
            driver.findElement(colorBlackCheckbox).click();
        } else if (color.equals("grey")) {
            driver.findElement(colorGreyCheckbox).click();
        }

        // Комментарий
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickFinalOrderButton() {
        WebElement button = driver.findElement(finalOrderButton);
        waitForClickable(button);
        button.click();
    }

    public void clickConfirmOrderButton() {
        WebElement button = driver.findElement(confirmOrderButton);
        waitForClickable(button);
        button.click();
    }

    // Проверка, что заказ оформлен успешно
    public boolean isOrderSuccessDisplayed() {
        WebElement successMessage = driver.findElement(orderSuccessMessage);
        waitForVisibility(successMessage);
        return successMessage.isDisplayed();
    }

    public String getOrderSuccessText() {
        WebElement successMessage = driver.findElement(orderSuccessMessage);
        waitForVisibility(successMessage);
        return successMessage.getText();
    }
}