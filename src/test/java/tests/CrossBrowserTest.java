package tests;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class CrossBrowserTest {
    private WebDriver driver;

    public static WebDriver getWebDriver(Browser browser) {
        switch (browser) {
            case CHROME:
                System.setProperty("webdriver.chrome.driver","C:/ChromeDriver/chromedriver.exe");
                return new ChromeDriver();
            case YANDEX:
                System.setProperty("webdriver.chrome.driver","C:/YandexDriver/yandexdriver.exe");
                return new ChromeDriver();
            default:
                return new ChromeDriver();
        }
    }
    @AfterEach
    public void after(){
        driver.quit();
    }


    public void openPage(){
        getWebDriver(Browser.CHROME);
    }
}
