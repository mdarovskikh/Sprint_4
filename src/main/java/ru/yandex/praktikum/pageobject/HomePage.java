package ru.yandex.praktikum.pageobject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage extends BasePage {

    // ЛОКАТОРЫ

    // 1. Кнопка "Заказать" вверх
    private final By topOrderButton = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and text()='Заказать']");

    // 2. Кнопка "Заказать" низ
    private final By bottomOrderButton = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and contains(@class, 'Button_Middle__1CSJM') and text()='Заказать']");

    // 3. Кнопка "Принять все куки" (если появляется баннер)
    private final By acceptCookiesButton = By.id("rcc-confirm-button");

    // 4. Логотип "Самокат" (в хедере)
    private final By scooterLogo = By.xpath("//a[contains(@class, 'Header_LogoScooter__3lsAR')]");

    // 5. Логотип "Яндекс" (в хедере)
    private final By yandexLogo = By.xpath("//a[contains(@class, 'Header_LogoYandex__3TSOI')]");

    // 6. Все стрелочки-аккордеоны в разделе "Вопросы о важном"
    private final By faqButtons = By.xpath("//div[contains(@class, 'accordion__button')]");

    // 7. Все тексты-ответы в разделе "Вопросы о важном"
    private final By faqPanels = By.xpath("//div[contains(@class, 'accordion__panel')]");

    // КОНСТРУКТОР

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // МЕТОДЫ

    // Открыть главную страницу
    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    // Закрыть куки-баннер, если он есть
    public void acceptCookiesIfPresent() {
        try {
            WebElement cookieButton = driver.findElement(acceptCookiesButton);
            if (cookieButton.isDisplayed()) {
                cookieButton.click();
            }
        } catch (Exception e) {
            // Баннера нет — ничего не делаем
        }
    }

    // Нажать верхнюю кнопку "Заказать"
    public void clickTopOrderButton() {
        WebElement button = driver.findElement(topOrderButton);
        waitForClickable(button);
        button.click();
    }

    // Нажать нижнюю кнопку "Заказать" (+ скроллим к ней)
    public void clickBottomOrderButton() {
        WebElement button = driver.findElement(bottomOrderButton);
        scrollToElement(button);
        waitForClickable(button);
        button.click();
    }

    // Кликнуть на стрелочку вопроса по индексу
    public void clickFaqButton(int index) {
        List<WebElement> buttons = driver.findElements(faqButtons);
        WebElement button = buttons.get(index);
        scrollToElement(button);
        waitForClickable(button);
        button.click();
    }

    // Получить текст ответа по индексу
    public String getFaqAnswerText(int index) {
        List<WebElement> panels = driver.findElements(faqPanels);
        WebElement panel = panels.get(index);
        waitForVisibility(panel);
        return panel.getText();
    }

    // Нажать на логотип "Самокат"
    public void clickScooterLogo() {
        WebElement logo = driver.findElement(scooterLogo);
        waitForClickable(logo);
        logo.click();
    }

    // Нажать на логотип "Яндекс"
    public void clickYandexLogo() {
        WebElement logo = driver.findElement(yandexLogo);
        waitForClickable(logo);
        logo.click();
    }
}
