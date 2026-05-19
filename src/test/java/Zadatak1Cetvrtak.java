import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak1Cetvrtak {
    public static void main(String[] args) {
        //Zadatak 3
//Otici na neki pretrazivac
//Zatim ukucati "Wikipedia" u polje za pretragu
//Odraditi pretragu i otvoriti stranicu
//Na stranici Wikipedia pretraziti "Nikola Tesla"

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com");
        driver.findElement(By.xpath("/html/body/div[2]/div[4]/form/div[1]/div/div[1]/div[1]/div[2]/textarea")).sendKeys("Wikipedia");
        driver.findElement(By.xpath("/html/body/div[2]/div[4]/form/div[1]/div/div[1]/div[1]/div[2]/textarea")).sendKeys(Keys.ENTER);
        driver.findElement(By.xpath("/html/body/div[3]/div/div[12]/div/div[2]/div[2]/div/div/div[1]/div/div/div/div[1]/div/div/span/a/h3")).click();
        driver.findElement(By.xpath("/html/body/main/div[2]/form/fieldset/div/input")).sendKeys("Nikola Tesla");
        driver.findElement(By.xpath("/html/body/main/div[2]/form/fieldset/div/div[2]/div/a[2]/div[2]")).click();



    }
}
