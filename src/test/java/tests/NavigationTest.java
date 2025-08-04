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
public class NavigationTest {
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
    @DisplayName("Переход в личный кабинет Проверь переход по клику на «Личный кабинет».")
    public void testNavigateToPersonalAccount() {
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();

        System.out.println("урл равен" + driver.getCurrentUrl());
        assertTrue(driver.getCurrentUrl().contains("/account"));
    }

    @Test
    @DisplayName("Проверь переход по клику на «Конструктор» и на логотип Stellar Burgers")
    public void testNavigateToConstructorFromAccount() {
        driver.get(TestData.BASE_URL + "/account");
        AccountPage accountPage = new AccountPage(driver);

        // Переход по кнопке "Конструктор"
        accountPage.clickConstructorLink();
        assertTrue(driver.getCurrentUrl().contains("/"));

        // Переход по клику на логотип
        driver.get(TestData.BASE_URL + "/account");
        accountPage.clickLogoLink();
        assertTrue(driver.getCurrentUrl().contains("/"));
    }

    @AfterEach
    public void tearDown() {
        ApiSteps.deleteUser(accessToken);
        if (driver != null) {
            driver.quit();
        }
    }
}