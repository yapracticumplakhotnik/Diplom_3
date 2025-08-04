package tests;
import config.TestData;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.RegisterPage;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
public class RegistrationTest {
    private WebDriver driver;
    private RegisterPage registerPage;

    @BeforeEach
    public void setUp() {
        driver = CrossBrowserTest.getWebDriver(Browser.YANDEX);
        driver.get(TestData.BASE_URL + "/register");
        registerPage = new RegisterPage(driver);
    }

    @Test
    @DisplayName("Регистрация Проверь:Успешную регистрацию.")
    public void testSuccessfulRegistration() throws InterruptedException {
        registerPage.registerUser("Test User", TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);
        // ставлю явное ожидание, чтобы зафиксировать переход до нужного заголовка
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/login"));

        // Проверяем, что после регистрации переходим на страницу входа
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @DisplayName("Регистрация Проверь: Ошибку для некорректного пароля. Минимальный пароль — шесть символов.")
    public void testRegistrationWithShortPassword() throws InterruptedException {
        registerPage.registerUser("Test User", TestData.TEST_USER_EMAIL, TestData.SHORT_PASSWORD);
        // Проверяем, что появляется сообщение об ошибке
        String errorMessage = registerPage.getErrorMessage();
        assertTrue(errorMessage.contains("Некорректный пароль"));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}