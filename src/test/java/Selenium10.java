import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class Selenium10 {

    WebDriver driver;  //deklarisemo driver

    //napomena: iskorisi implicit i explicit wait na Slack-u, pise Selenium10 sa cekanjima

    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");
    }

    @BeforeMethod
    public void pageSetup(){
        WebElement practiceButton = driver.findElement(By.id("menu-item-20"));
        practiceButton.click();
        WebElement testLoginPageButton = driver.findElement(By.linkText("Test Login Page"));
        testLoginPageButton.click();
    }

    @Test(priority = 1)
    public void userCanLogIn(){
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logOutButton.isDisplayed());
        WebElement loggedInMessage = driver.findElement(By.className("has-text-align-center"));
        Assert.assertTrue(loggedInMessage.isDisplayed());
    }

    @Test(priority = 2)
    public void usercCanLogOut(){
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement logOutButton = driver.findElement(By.linkText("Log out"));
        logOutButton.click();

        WebElement loginForm = driver.findElement(By.id("login"));
        Assert.assertTrue(loginForm.isDisplayed());

    }

    @Test
    public void notValidUsername(){
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student1");
        passwordField.clear();
        passwordField.sendKeys("Password123");
        submitButton.click();

        WebElement usernameError = driver.findElement(By.id("error"));
        Assert.assertTrue(usernameError.isDisplayed());
    }

    @Test
    public void notValidPassword(){
        WebElement usernameField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        usernameField.clear();
        usernameField.sendKeys("student");
        passwordField.clear();
        passwordField.sendKeys("Password1234");
        submitButton.click();

        WebElement passwordError = driver.findElement(By.id("error"));
        Assert.assertTrue(passwordError.isDisplayed());
    }

    @AfterMethod
    public void clearCookies(){
        driver.manage().deleteAllCookies();
    }

    @AfterClass
    public void tearDown(){
       driver.quit();
    }
}
