import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class FormTests {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
        driver.manage().window().maximize();
    }

    @Test
    public void fillForm() {
        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName")).sendKeys("John");
        driver.findElement(By.id("lastName")).sendKeys("Doe");
        driver.findElement(By.id("userEmail")).sendKeys("john.doe@example.com");
        driver.findElement(By.id("userNumber")).sendKeys("1234567890");

        WebElement maleRadio = driver.findElement(By.cssSelector("label[for='gender-radio-1']"));
        js.executeScript("arguments[0].scrollIntoView(true);", maleRadio);
        maleRadio.click();

        WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
        js.executeScript("arguments[0].click();", dob);
        WebElement month = driver.findElement(By.cssSelector(".react-datepicker__month-select"));
        new Select(month).selectByVisibleText("May");
        WebElement year = driver.findElement(By.cssSelector(".react-datepicker__year-select"));
        new Select(year).selectByVisibleText("1990");
        driver.findElement(By.cssSelector(".react-datepicker__day--010")).click();

        WebElement subjects = driver.findElement(By.id("subjectsInput"));
        subjects.sendKeys("Maths");
        subjects.sendKeys("\n");

        WebElement sports = driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']"));
        js.executeScript("arguments[0].scrollIntoView(true);", sports);
        sports.click();

        driver.findElement(By.id("currentAddress")).sendKeys("123 Main St");

        WebElement state = driver.findElement(By.id("react-select-3-input"));
        state.sendKeys("NCR");
        state.sendKeys("\n");
        WebElement city = driver.findElement(By.id("react-select-4-input"));
        city.sendKeys("Delhi");
        city.sendKeys("\n");

        WebElement submit = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].scrollIntoView(true);", submit);
        js.executeScript("arguments[0].click();", submit);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
        String modalText = driver.findElement(By.className("table-responsive")).getText();
        Assert.assertTrue(modalText.contains("John"));
        Assert.assertTrue(modalText.contains("Doe"));
        Assert.assertTrue(modalText.contains("john.doe@example.com"));
        Assert.assertTrue(modalText.contains("1234567890"));
        Assert.assertTrue(modalText.contains("Male"));
        Assert.assertTrue(modalText.contains("123 Main St"));
        Assert.assertTrue(modalText.contains("NCR"));
        Assert.assertTrue(modalText.contains("Delhi"));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
