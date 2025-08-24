package QA32;

import CategoriePage.CategoriePage;
import ViewCartPage.ViewCartPage;
import WishlistPage.WishlistPage;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class FinalProject_BookWormPom {


    static WebDriver driver = new ChromeDriver();
    CategoriePage categoriePage = new CategoriePage(driver);
    WishlistPage wishlistPage = new WishlistPage(driver);
    ViewCartPage viewCartPage = new ViewCartPage(driver);

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    Actions actions = new Actions(driver);




    @BeforeClass
    public void OpenUrlWindow () {
        //Open https://bookworm.madrasthemes.com/
        driver.get("https://bookworm.madrasthemes.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
    }

    @Test
    public void Task1() throws InterruptedException {
        //Navigate to Categories Page,
        categoriePage.NavigateToCategories();
        // Pick a book from Categories Page
        categoriePage.SelectFavoriteBook();
        //add it to Wishlist
        categoriePage.AddFavoriteBook();
        //Navigate to Wishlist (by clicking on the heart icon from the header)
        Thread.sleep(3000);
        // Navigate to Wishlist (by clicking on the heart icon from the header)
        categoriePage.HeartButton_Wishlist();
        // edit the title
        wishlistPage.ClickOnPencil();
        //Click on opened title field
        WebElement element = driver.findElement(By.xpath("//*[@id='yith-wcwl-form']/div[1]/div[2]/input"));
        //Select text
        element.sendKeys(Keys.CONTROL + "a");
        //Delete text
        element.sendKeys("Katerina's wishlist");
        //Change title
        wishlistPage.EnterNewTitle();

        //Validate that the book is successfully added to the Wishlist
        String actualProduct = driver.findElement(By.cssSelector("#yith-wcwl-row-32 > td.product-name > a")).getText();
        String expectedProduct = "Camino Winds";
        Assert.assertEquals(actualProduct, expectedProduct);
        if (actualProduct.equals(expectedProduct)) {
            System.out.println("Book is successfully added to the Wishlist");
        } else {
            System.out.println("Book is not added to the Wishlist");
        }
        //Validate that the title is successfully edited
        WebElement element1 = driver.findElement(By.xpath("//*[@id='yith-wcwl-form']/div[1]/div[2]/input"));
        Assert.assertEquals(element1.getAttribute("value"), "Katerina's wishlist");


    }

    @Test
    public void Task2() {
        //Navigate to Categories Page,
        categoriePage.NavigateToCategories();
        // Pick a book from Categories Page
        categoriePage.SelectFavoriteBook();
        //Add a book to the cart
        categoriePage.AddInCartButton();
        //View cart
        viewCartPage.ViewMyCart();
        //proceed to Checkout
        viewCartPage.ProceedToCheckoutButton();
        //Fill in the checkout form
        viewCartPage.FillCheckoutForm();
        //Select from drop down menu -Country
        WebElement SelectCountry = driver.findElement(By.xpath("//*[@id='billing_country_field']/span/span/span[1]/span"));
        SelectCountry.sendKeys("North Macedonia");
        SelectCountry.sendKeys(Keys.ENTER);
        //Fill in the checkout form
        viewCartPage.FillCheckOut2();
        //Fill in the checkout form -shipping to new address
        viewCartPage.ShipToNewAdrress();
        //proceed to Place Order
        viewCartPage.PlaceOrder();
        //Validate that the order is successful

        String actualMessageCondition = driver.findElement(By.xpath("//*[@id='post-8']/div[2]/div/div/div/div/div/h6")).getText();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='post-8']/div[2]/div/div/div/div/div/h6")));
        String expectedCondition = "Thank you. Your order has been received.";
        Assert.assertEquals(actualMessageCondition, expectedCondition);
        if (actualMessageCondition.equals(expectedCondition)) {
            System.out.println("Your order has been received");
        } else {
            System.out.println("Your order has not been received");
        }

    }

    @AfterClass
    public void Quit() {
        driver.quit();
    }

}

