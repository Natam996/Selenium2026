import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak4Cetvrtak {
    public static void main(String[] args) throws InterruptedException {

        //Zadatak 4
        // Na linku https://practicetestautomation.com/ otici do login stranice, uradite log in i dodajte asertacije

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com/");
        Thread.sleep(3000);
        WebElement practiceID = driver.findElement(By.id("menu-item-20"));  //mozda je razumnije da se napise practiceButton
        practiceID.click();
        WebElement testLoginPage = driver.findElement(By.linkText("Test Login Page"));
        testLoginPage.click();
        WebElement boxUsername = driver.findElement(By.id("username"));
        boxUsername.clear();
        boxUsername.sendKeys("student");
        WebElement boxPassword = driver.findElement(By.id("password"));
        boxPassword.clear();
        boxPassword.sendKeys("Password123");
        WebElement boxSubmit = driver.findElement(By.id("submit"));
        boxSubmit.click();

        //asertacija, proveravamo da li smo se stvarno ulogovali

        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);  //prva provera da li se poklapaju url

    }
}
