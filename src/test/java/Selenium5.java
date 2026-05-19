import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.ArrayList;

public class Selenium5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.bing.com/");

        Thread.sleep(3000);

        WebElement searchBox = driver.findElement(By.id("sb_form_q"));
        searchBox.sendKeys("Wikipedia");

        WebElement searchButton = driver.findElement(By.id("search_icon"));
        searchButton.click();

        WebElement wikipediaLink = driver.findElement(By.linkText("Wikipedia"));
        wikipediaLink.click();

        ArrayList<String> tabList = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabList.get(1));

        Thread.sleep(1000);
        WebElement wikipediaSearchBox = driver.findElement(By.id("searchInput"));
        wikipediaSearchBox.sendKeys("Nikola Tesla");

        // By class - Prvi nacin
        /*WebElement searchButton1 = driver.findElement(By.cssSelector(".pure-button.pure-button-primary-progressive"));
        searchButton1.click();*/

        // Drugi nacin
        WebElement searchButton2 = driver.findElement(By.cssSelector("button[type='submit']"));
        searchButton2.click();

        //testiranje, asertacija

        Thread.sleep(1000);
        //asertacija po url
        String expectedURL = "https://en.wikipedia.org/wiki/Nikola_Tesla";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        //asertacija po nazivu stranice
        WebElement pageTitle = driver.findElement(By.id("firstHeading"));
        Assert.assertEquals(pageTitle.getText(), "Nikola Tesla");

        //asertacija po slici, da li je ima ili ne
        WebElement pageImage = driver.findElement(By.className("infobox-image"));
        Assert.assertTrue(pageImage.isDisplayed());

        //-------------------------------

        String expectedAltText = "Head-and-shoulder photograph of a slender man with dark hair and moustache, dark suit and white-collar shirt";
        String actualAltText = pageImage.findElement(By.tagName("img")).getAttribute("alt");
        Assert.assertEquals(actualAltText, expectedAltText);
    }
}
