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
import pages.AccountPage;
import pages.HomePage;
import steps.ApiSteps;
import steps.UserSteps;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
public class LogoutTest {
    private WebDriver driver;
    private String accessToken;

    @BeforeEach
    public void setUp() {
        driver = CrossBrowserTest.getWebDriver(Browser.CHROME);
        driver.get(TestData.BASE_URL + "/login");
        accessToken = ApiSteps.createUser(
                TestData.TEST_USER_EMAIL,
                TestData.TEST_USER_PASSWORD,
                "Test User"
        );
        UserSteps.loginUser(driver, TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);
    }

    @Test
    @DisplayName("Выход из аккаунта Проверь выход по кнопке «Выйти» в личном кабинете.")
    public void testLogoutFromAccount() {
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();
        AccountPage accountPage = new AccountPage(driver);
        accountPage.clickLogoutButton();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/login"));
        // После выхода должны оказаться на странице входа
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @AfterEach
    public void tearDown() {
        ApiSteps.deleteUser(accessToken);
        if (driver != null) {
            driver.quit();
        }
    }
}
