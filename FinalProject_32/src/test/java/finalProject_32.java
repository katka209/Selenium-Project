import HomePage.HomePage;
import ProductPage.ProductPage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class finalProject_32 {

    static WebDriver driver = new EdgeDriver();
    HomePage homePage = new HomePage(driver);
    ProductPage productPage = new ProductPage();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    ContactPage contactPage = new ContactPage(driver);
    Actions actions = new Actions(driver);


    @BeforeClass
    public void before() {
        //1.First, lets navigate to the homepage of our Project site:

        driver.get("https://electro.madrasthemes.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

    }

    @Test

    public void Test1_TrendingStylesTest() {

        //2.Next, from the secondary menu choose the following:Trending Styles
        homePage.GoOnTrendingStyles();
        //3.On this step, we need to add the following product to Wishlist: //Purple Solo 2 Wireless
        homePage.SearchProduct();
        homePage.EnterSearch();
        //4.After we have added the product to Wishlist, we need to navigate to our Wishlist page:
        productPage.Cart();
        productPage.WishList();
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("View cart")));
        productPage.CartView();
        //5.Once we opened our Wishlist, we need to confirm product was//added successfully:

        String AddedProduct = driver.findElement(By.xpath("//a[text()='Purple Solo 2 Wireless']")).getText();
        String SearchedProduct = "Purple Solo 2 Wireless";
        Assert.assertEquals(AddedProduct, SearchedProduct);
        if (AddedProduct.equals(SearchedProduct)) {
            System.out.printf("Product is in the cart");
        } else {
            System.out.printf("Product is not in the cart");
        }
        // 6.From the Wishlist, we need to go back to Homepage:

        productPage.ReturAtHomepage();
    }

    @Test
    public void Test2_ContactPage() {
        //7.With this step, we will navigate to Contact page:
        homePage.ContactPage();
        //8.On this page, we will fill in message details and send message:
        contactPage.enterFirstName();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='wpforms-5460-field_0']")));
        contactPage.enterLastName();
        contactPage.enterEmailField();
        contactPage.enterMessage();
        contactPage.clickButton();

        WebElement MessageButton = driver.findElement(By.xpath("//*[@id=\"wpforms-submit-5460\"]"));

        actions.scrollToElement(MessageButton);
        actions.contextClick(MessageButton);

        //9.Final step would be to verify message was successfully sent:
        String actualMessage = driver.findElement(By.xpath("//*[@id=\"wpforms-confirmation-5460\"]/p")).getText();
        String expectedMessage = "Thanks for contacting us! We will be in touch with you shortly.";
        Assert.assertEquals(actualMessage, expectedMessage);

    }

    @AfterClass
    public static void afterClass() {

          driver.quit();
    }

    @Test
    public void Test3_generic() {
        homePage.SearchProduct();
        ArrayList<String> MyCartProducts = homePage.ProductInCart();


        for (String ProductsInCart :MyCartProducts) {

            driver.findElement(By.id("search")).sendKeys(Keys.ENTER);
            driver.findElement(By.name("add-to-cart")).click();

        }
        }
    }



