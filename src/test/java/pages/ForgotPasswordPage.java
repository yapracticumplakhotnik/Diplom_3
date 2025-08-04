package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {
    private final By emailField = By.xpath(".//label[text()='Email']/following-sibling::input");
    private final By restoreButton = By.xpath(".//button[text()='Восстановить']");
    private final By loginLink = By.xpath(".//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    public void restorePassword(String email) {
        sendKeys(emailField, email);
        click(restoreButton);
    }

    public void clickLoginLink() {
        click(loginLink);
    }
}