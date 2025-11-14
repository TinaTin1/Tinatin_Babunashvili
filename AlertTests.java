import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlertTests {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void alertWithTextboxTest() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        // Ждем, пока вкладка "Alert with Textbox" станет кликабельной
        WebElement alertTab = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#Textbox']")));
        alertTab.click();

        // Ждем, пока кнопка "click the button to demonstrate the prompt box" станет кликабельной
        WebElement promptButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[onclick='promptbox()']")));
        promptButton.click();

        // Работа с alert
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String name = "John Doe";  // Здесь можно поставить свое имя и фамилию
        alert.sendKeys(name);
        alert.accept();

        // Проверка результата
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo1")));
        Assert.assertTrue(result.getText().contains(name), "Текст в alert не совпадает с ожидаемым!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
