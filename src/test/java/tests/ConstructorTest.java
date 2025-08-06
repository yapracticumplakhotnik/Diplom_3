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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;
import java.time.Duration;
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
    @DisplayName("Раздел «Конструктор» Проверь, что работают переходы к разделам:«Булки»")
    public void testConstructorSectionsBuns() {
        HomePage homePage = new HomePage(driver);
        homePage.clickSaucesSection();
        homePage.clickBunsSection();
        //проверяем чтобы раздел был подчеркнут
            WebElement bunsTabActive = driver.findElement(By.xpath("//span[text()='Булки']/parent::div[contains(@class, 'tab_tab__1SPyG tab_tab_type_current__2BEPc')]"));
        assertTrue(bunsTabActive.isDisplayed(), "Раздел 'Булки' не выделен по умолчанию");
    }

    @Test
    @DisplayName("Раздел «Конструктор» Проверь, что работают переходы к разделам:«Соусы»")
    void testConstructionSaucesSectionSwitching() {
        HomePage homePage = new HomePage(driver);
        homePage.clickSaucesSection();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        //проверяем чтобы раздел был подчеркнут
        WebElement saucesTabActive = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Соусы']/parent::div[contains(@class, 'tab_tab__1SPyG tab_tab_type_current__2BEPc')]")));
        assertTrue(saucesTabActive.isDisplayed(), "Раздел 'Соусы' не выделен после клика");
    }

    @Test
    @DisplayName("Раздел «Конструктор» Проверь, что работают переходы к разделам:«Начинки».")
    public void testConstructorFillingsSection() {
        HomePage homePage = new HomePage(driver);
       homePage.clickFillingsSection();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        //проверяем чтобы раздел был подчеркнут
        WebElement fillingsTabActive = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Начинки']/parent::div[contains(@class, 'tab_tab__1SPyG tab_tab_type_current__2BEPc')]")));
        assertTrue(fillingsTabActive.isDisplayed(), "Раздел 'Начинки' не выделен после клика");
    }


    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}