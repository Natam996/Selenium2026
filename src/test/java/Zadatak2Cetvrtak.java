import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak2Cetvrtak {
    public static void main(String[] args) throws InterruptedException {
        //Otici na neki pretrazivac
//Zatim ukucati "Wikipedia" u polje za pretragu
//Odraditi pretragu i otvoriti stranicu
//Na stranici Wikipedia pretraziti "Nikola Tesla"   SADA SA LOKATORIMA!!!

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com");

        Thread.sleep(3000);
        WebElement searchBoxByID = driver.findElement(By.id("sb_form_q"));
        searchBoxByID.sendKeys("Wikipedia");
        searchBoxByID.sendKeys(Keys.ENTER);
        WebElement searchBoxByLinkText = driver.findElement(By.linkText("Wikipedia"));
        searchBoxByLinkText.sendKeys(Keys.ENTER);

        ArrayList<String> listOfTabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listOfTabs.get(1));   // kada klinkemo na sajt Wikipedia javlja se jos jedan tab na kojem se otvara taj sajt. Mi hocemo da radimo na tom drugom tabu koji ima indeks 1.

        WebElement searchWikipediaByID = driver.findElement(By.id("searchInput"));
        searchWikipediaByID.sendKeys("Nikola Tesla");
        searchWikipediaByID.sendKeys(Keys.ENTER);  // umesto da preko tastature kliknem ENTER, moglo je i da se klikne na lupu (trazi se lokator za tu lupu)


    }
}
