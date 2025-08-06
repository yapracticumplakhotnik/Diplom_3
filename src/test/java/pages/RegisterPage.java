package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private final By nameField = By.xpath(".//label[text()='Имя']/following-sibling::input");
    private final By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath(".//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath(".//a[text()='Войти']");
    private final By errorMessage = By.xpath(".//p[@class='input__error text_type_main-default']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registerUser(String name, String email, String password) throws InterruptedException {
        sendKeys(nameField, name);
        sendKeys(emailField, email);
        sendKeys(passwordField, password);
        click(registerButton);
    }

    public void clickLoginLink() {
        click(loginLink);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}