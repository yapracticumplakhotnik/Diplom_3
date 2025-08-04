package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {
    private final By profileLink = By.xpath(".//a[text()='Профиль']");
    private final By constructorLink = By.xpath(".//p[text()='Конструктор']");
    private final By logoLink = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']");
    private final By logoutButton = By.xpath(".//button[text()='Выход']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public void clickProfileLink() {
        click(profileLink);
    }

    public void clickConstructorLink() {
        click(constructorLink);
    }

    public void clickLogoLink() {
        click(logoLink);
    }

    public void clickLogoutButton() {
        click(logoutButton);
    }
}