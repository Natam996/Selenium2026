package Domaci10nedelja;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class DomaciPonedeljak {
    //https://practice.expandtesting.com/login
    //Odraditi registraciju i login koristecu anotacije

    WebDriver driver;
    String username = "practiceeee1235";
    String password = "SecretPassword1!";

    @BeforeClass
    public void setup(){
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void pageSetup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practice.expandtesting.com/login");
        Thread.sleep(5000);
        WebElement hereText = driver.findElement(By.linkText("here"));
        hereText.click();
    }

    @Test (priority = 1)
    public void registration() throws InterruptedException {

        WebElement usernameRegister = driver.findElement(By.id("username"));
        WebElement passwordRegister = driver.findElement(By.id("password"));
        WebElement confirmPassword = driver.findElement(By.id("confirmPassword"));


        usernameRegister.clear();
        usernameRegister.sendKeys(username);
        passwordRegister.clear();
        passwordRegister.sendKeys(password);
        confirmPassword.clear();
        confirmPassword.sendKeys(password);
        WebElement registerButton = driver.findElement(By.cssSelector("button[type='submit']"));
        registerButton.click();  //uspesna registracija



        //asertacija da smo se uspesno registrovali:
        //asertacija da se prikazuje poruka da smo se uspesno registrovali
        //WebElement registeredMessage = driver.findElement(By.id("flash-message"));
        //Assert.assertTrue(registeredMessage.isDisplayed());

    }
        @Test(priority = 2)
        public void login() {
            WebElement usernameLogin = driver.findElement(By.id("username"));
            WebElement passwordLogin = driver.findElement(By.id("password"));
            WebElement loginButton = driver.findElement(By.id("submit-login"));
            usernameLogin.clear();
            usernameLogin.sendKeys(username);
            passwordLogin.clear();
            passwordLogin.sendKeys(password);
            loginButton.click();

            //asertacija da smo se ulogovali
            WebElement loginMessage = driver.findElement(By.id("username"));
            Assert.assertTrue(loginMessage.getText().equals("Hi, " + username + "!"));

        }







}
