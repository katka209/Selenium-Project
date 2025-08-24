package QA32;

import CategoriePage.CategoriePage;
import ViewCartPage.ViewCartPage;
import WishlistPage.WishlistPage;
import org.junit.After;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class FinalProject_negativeScenario {


    static WebDriver driver = new ChromeDriver();
    CategoriePage categoriePage = new CategoriePage(driver);
    WishlistPage wishlistPage = new WishlistPage(driver);
    ViewCartPage viewCartPage = new ViewCartPage(driver);

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    Actions actions = new Actions(driver);

    @BeforeClass
    public void OpenUrlWindowNegative() {
        //Open https://bookworm.madrasthemes.com/

        driver.get("https://bookworm.madrasthemes.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
    }

    @Test
    public void Task1Negative () throws InterruptedException {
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
        element.sendKeys("@@@@@@@@@@@@@@@@@@@@@@@@@@@%%%%%%%%%%%%%^^^^^^^^^^&&&&&&&&******(((((******^^^^^^");
        //Change title
        wishlistPage.EnterNewTitle();
        //Validate that the title is successfully edited
        WebElement element1 = driver.findElement(By.xpath("//*[@id='yith-wcwl-form']/div[1]/div[2]/input"));
        Assert.assertEquals(element1.getAttribute("value"), "Text entered is not valid");
    }


    @Test
    public void Task2Negative() {
        //Navigate to Categories Page,
        categoriePage.NavigateToCategories();
        // Pick a book from Categories Page
        categoriePage.AddBookInCart();
        //Add a book to the cart
        categoriePage.AddInCartButton();
        //View cart
        viewCartPage.ViewMyCart();
        ////proceed to Checkout
        viewCartPage.ProceedToCheckoutButton();
        //proceed to Checkout
        viewCartPage.NegativeScenario();
        //Select from drop down menu -Country
        WebElement SelectCountry = driver.findElement(By.xpath("//*[@id='billing_country_field']/span/span/span[1]/span"));
        SelectCountry.sendKeys("North Macedonia");
        SelectCountry.sendKeys(Keys.ENTER);
        //Fill in the checkout form
        viewCartPage.negative2();
        //Fill in the checkout form -shipping to new address
        viewCartPage.ShipToNewAdrress();
        //proceed to Place Order
        viewCartPage.PlaceOrder();
        //Validate that the order is successful

        String actualMessageCondition = driver.findElement(By.xpath("/html/body/main/div/div[2]/div/div/form[3]/div[1]/ul")).getText();

        String expectedCondition = "An account is already registered with your email address. Please log in.";
        Assert.assertEquals(actualMessageCondition, expectedCondition);
        if (actualMessageCondition.equals(expectedCondition)) {
            System.out.println("Test pass successfully");
        } else {
            System.out.println("Test not pass successfully");
        }

    }

    @AfterClass
    public void Quit() {
        driver.quit();
    }
    }
