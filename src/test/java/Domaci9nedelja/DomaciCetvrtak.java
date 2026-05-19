package Domaci9nedelja;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DomaciCetvrtak {
    public static void main(String[] args) throws InterruptedException {

        //Na sajtu https://www.saucedemo.com/ otvoriti login stranicu i izvrsiti logovanje koristeci:
        //1) validne kredencijale
        //2) nevalidne kredencijale
        //- Koristiti asertacije

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.saucedemo.com/");
        Thread.sleep(3000);
        WebElement boxUsername = driver.findElement(By.id("user-name"));
        boxUsername.sendKeys("standard_user");
        WebElement boxPassword = driver.findElement(By.id("password"));
        boxPassword.sendKeys("secret_sauce");
        WebElement boxSubmit = driver.findElement(By.id("login-button"));
        boxSubmit.click(); //logvanje sa validnim kredencijalima

        //asertacija po url
        String expectedURL = "https://www.saucedemo.com/inventory.html";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        //asertacija po klasi
        WebElement expectedAppLogo = driver.findElement(By.className("app_logo"));
        Assert.assertTrue(expectedAppLogo.isDisplayed());

        driver.navigate().back();  //vracanje na prethodnu stranicu

        Thread.sleep(3000);

        WebElement boxUsername1 = driver.findElement(By.id("user-name"));
        boxUsername1.sendKeys("standard_user");
        WebElement boxPassword1 = driver.findElement(By.id("password"));
        boxPassword1.sendKeys("standard_user");
        WebElement boxSubmit1 = driver.findElement(By.id("login-button"));
        boxSubmit1.click(); //logvanje sa NEvalidnim kredencijalima

        //asertacija po url
        String expectedURL1 = "https://www.saucedemo.com/";
        String actualURL1 = driver.getCurrentUrl();
        Assert.assertEquals(actualURL1, expectedURL1);

        //asertacija po css (error poruka)
        WebElement expectedError = driver.findElement(By.cssSelector(".error-message-container.error"));
        Assert.assertTrue(expectedError.isDisplayed());


    }
}
