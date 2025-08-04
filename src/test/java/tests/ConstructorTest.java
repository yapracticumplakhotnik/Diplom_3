package tests;

import config.TestData;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.HomePage;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
public class ConstructorTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = CrossBrowserTest.getWebDriver(Browser.CHROME);
        driver.get(TestData.BASE_URL);
    }

    @Test
    @DisplayName("Раздел «Конструктор» Проверь, что работают переходы к разделам:«Булки»,«Соусы»,«Начинки».")
    public void testConstructorSections() {
        HomePage homePage = new HomePage(driver);

        // Проверяем переход к разделу "Булки"
        homePage.clickSaucesSection();
        homePage.clickBunsSection();
        assertTrue(driver.findElement(By.xpath(".//h2[text()='Булки']")).isDisplayed());

        // Проверяем переход к разделу "Соусы"

        homePage.clickSaucesSection();
        assertTrue(driver.findElement(By.xpath(".//h2[text()='Соусы']")).isDisplayed());

        // Проверяем переход к разделу "Начинки"

        homePage.clickFillingsSection();
        assertTrue(driver.findElement(By.xpath(".//h2[text()='Начинки']")).isDisplayed());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}