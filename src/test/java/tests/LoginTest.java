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
import pages.ForgotPasswordPage;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;
import steps.ApiSteps;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
public class LoginTest {
    private WebDriver driver;
    private String accessToken;

    @BeforeEach
    public void setUp() {
        driver = CrossBrowserTest.getWebDriver(Browser.CHROME);
        accessToken = ApiSteps.createUser(
                TestData.TEST_USER_EMAIL,
                TestData.TEST_USER_PASSWORD,
                "Test User"
        );
    }

    @Test
    @DisplayName("Вход Проверь:вход по кнопке «Войти в аккаунт» на главной")
    public void testLoginFromHomePage() {
        driver.get(TestData.BASE_URL);
        HomePage homePage = new HomePage(driver);
        homePage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);

        //ждём переход
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        System.out.println("урл равен" + driver.getCurrentUrl());
        //проверяем что отображается кнопка на главной страницы после входа
        assertTrue(homePage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход Проверь: вход через кнопку «Личный кабинет»")
    public void testLoginFromPersonalAccount() {
        //идем сначала в лк
        driver.get(TestData.BASE_URL);
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();
        //логируемся и жмем войти
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);
        //ждём переход
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        System.out.println("урл равен" + driver.getCurrentUrl());
        //проверяем что отображается кнопка на главной страницы после входа
        assertTrue(homePage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход Проверь:вход через кнопку в форме регистрации")
    public void testLoginFromRegisterPage() {
        HomePage homePage = new HomePage(driver);
        driver.get(TestData.BASE_URL + "/register");
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);

        //ждём переход
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        System.out.println("урл равен" + driver.getCurrentUrl());
        //проверяем что отображается кнопка на главной страницы после входа
        assertTrue(homePage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход Проверь:вход через кнопку в форме восстановления пароля")
    public void testLoginFromForgotPasswordPage() {
        HomePage homePage = new HomePage(driver);
        driver.get(TestData.BASE_URL + "/forgot-password");
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestData.TEST_USER_EMAIL, TestData.TEST_USER_PASSWORD);

        //ждём переход
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        System.out.println("урл равен" + driver.getCurrentUrl());
        //проверяем что отображается кнопка на главной страницы после входа
        assertTrue(homePage.isOrderButtonDisplayed());
    }

    @AfterEach
    public void tearDown() {
        ApiSteps.deleteUser(accessToken);
        if (driver != null) {
            driver.quit();
        }
    }
}
