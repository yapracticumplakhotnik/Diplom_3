package steps;

import config.TestData;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;


public class UserSteps {
    public static void registerNewUser(WebDriver driver) throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.registerUser(
                "Test User",
                TestData.TEST_USER_EMAIL,
                TestData.TEST_USER_PASSWORD
        );
    }

    public static void loginUser(WebDriver driver, String email, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
    }
}