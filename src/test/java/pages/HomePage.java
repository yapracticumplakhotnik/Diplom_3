package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By loginButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By bunsSection = By.xpath(".//span[text()='Булки']");
    private final By saucesSection = By.xpath(".//span[text()='Соусы']");
    private final By fillingsSection = By.xpath(".//span[text()='Начинки']");
    private final By orderButton = By.xpath(".//button[text()='Оформить заказ']");
    private final By assembleBurger = By.xpath(".//h1[text()='Соберите бургер']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void clickPersonalAccountButton() {
        click(personalAccountButton);
    }

    public void clickBunsSection() {
        click(bunsSection);
    }

    public void clickSaucesSection() {
        click(saucesSection);
    }
    public void clickFillingsSection() {
        click(fillingsSection);
    }

    public boolean isOrderButtonDisplayed() {
        return isElementDisplayed(orderButton);
    }
    public boolean isAssembleBurgerDisplayed(){
        return isElementDisplayed(assembleBurger);
    }
}
