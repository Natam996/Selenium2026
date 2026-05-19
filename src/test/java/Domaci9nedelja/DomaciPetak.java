package Domaci9nedelja;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DomaciPetak {
    public static void main(String[] args) throws InterruptedException {

        //Domaci
        //
        //https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2
        //Testirati dodavanje knjige u korpu i da li se knjiga obrise kada obrisete kolacice.

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.amazon.com/Selenium-Framework-Design-Data-Driven-Testing/dp/1788473574/ref=sr_1_2?dchild=1&keywords=selenium+test&qid=1631829742&sr=8-2");
        Thread.sleep(2000);

        WebElement addToCartButton = driver.findElement(By.id("addToCart_feature_div"));
        addToCartButton.click();
        Thread.sleep(2000);

        WebElement goToCartButton = driver.findElement(By.linkText("Go to Cart"));
        goToCartButton.click();

        //asertacija po url
        String expectedURL = "https://www.amazon.com/cart?ref_=ox_ewc_ret_gtc_dsk_us";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL, expectedURL);

        //asertacija po ikoni korpe, da li postoji neki broj u korpi veci od nule
        WebElement cartNumber = driver.findElement(By.id("nav-cart-count"));
        Assert.assertFalse(cartNumber.getText().contains("0"));

        // Brisanje kolacica
        driver.manage().deleteAllCookies();

        // Refresh stranice
        driver.navigate().refresh();

        // Provera da li je korpa prazna (po url)
        String expectedURLafterCookiesDelete = "https://www.amazon.com/cart?ref_=ox_ewc_ret_gtc_dsk_us";
        String actualtUrlafterCookiesDelete = driver.getCurrentUrl();
        Assert.assertEquals(actualtUrlafterCookiesDelete,expectedURLafterCookiesDelete);

        //Provera da li je korpa prazna po broju u korpi (da li je nula sada)
        WebElement cartNumberZero = driver.findElement(By.id("nav-cart-count"));
        Assert.assertTrue(cartNumberZero.getText().contains("0"));

        //Proverava da li se pokazuje poruka na starnici da je korpa prazna
        WebElement emptyCartMessage = driver.findElement(By.id("sc-empty-cart"));
        Assert.assertTrue(emptyCartMessage.getText().contains("Your Amazon Cart is empty"));

    }
}
