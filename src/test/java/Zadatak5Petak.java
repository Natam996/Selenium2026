import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak5Petak {
    public static void main(String[] args) throws InterruptedException {

        // Zadatak 5
        // Ulogovati se na wordpress i proverite da li ste ulogovani na vas nalog

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com/");
        WebElement logInButton = driver.findElement(By.linkText("Log in"));
        logInButton.click();
        Thread.sleep(4000);
        WebElement usernameField = driver.findElement(By.id("usernameOrEmail"));
        String validUsername = "snow77547";
        usernameField.sendKeys(validUsername);
        Thread.sleep(4000);
        WebElement continueButton = driver.findElement(By.cssSelector("button[type='submit']"));
        continueButton.click();
        Thread.sleep(4000);
        WebElement passwordField = driver.findElement(By.id("password"));
        String validPassword = "smallpenguin1!";
        passwordField.sendKeys(validPassword);
        Thread.sleep(4000);
        continueButton.click();

        //---------

        //asertacija, provera da li sam se stvarno ulogovala
        //provera da li stvarno imam na sajtu imam dugme "Howdy, validusername!"

        WebElement howdyMessage = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        System.out.println(howdyMessage.getText());

    }
}
