import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class Zadatak6Ponedeljak {

    WebDriver driver;

    @BeforeMethod
    public void setUp(){
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.navigate().to("https://www.saucedemo.com/");
    }

    @Test(priority = 1)
    public void userCanLogIn() throws InterruptedException {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        usernameField.clear();
        usernameField.sendKeys("standard_user");
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        String expectedURL = "https://www.saucedemo.com/inventory.html";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        WebElement tittleProducts = driver.findElement(By.className("title"));
        Assert.assertTrue(tittleProducts.isDisplayed());

    }

    @Test(priority = 2)
    public void userCanLogOut() throws InterruptedException {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        usernameField.clear();
        usernameField.sendKeys("standard_user");
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        WebElement menuButton = driver.findElement(By.id("react-burger-menu-btn"));
        menuButton.click();

        Thread.sleep(5000);

        WebElement logOutButton = driver.findElement(By.linkText("Logout"));
        logOutButton.click();



    }

    @Test(priority = 3)
    public void invalidUsernameOrPassword() throws InterruptedException {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        usernameField.clear();
        usernameField.sendKeys("standard_user1");
        passwordField.clear();
        passwordField.sendKeys("secret_sauce");
        loginButton.click();

        WebElement errorMessage = driver.findElement(By.cssSelector(".error-message-container.error"));
        Assert.assertTrue(errorMessage.isDisplayed());

        Thread.sleep(5000);

    }

    @AfterMethod
    public void clearCookies(){
        driver.quit();
    }
}
