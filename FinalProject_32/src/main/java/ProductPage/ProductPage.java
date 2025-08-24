package ProductPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.logging.Handler;

public class ProductPage {
    WebDriver driver;
    By AddProductInCart = By.name("add-to-cart");
    By NavigateToWishList = By.xpath("//*[@id='masthead']/div[1]/div[1]/div[2]/div[4]/a/i");
    By OpenWishList = By.linkText("View cart");
    By HomePage = By.linkText("Home");

    public ProductPage( driver) {
        this.driver = driver;
    }

    public void Cart() {
        driver.findElement(AddProductInCart).click();
    }

    public void WishList() {
        driver.findElement(NavigateToWishList).click();
    }

    public void CartView() {
        driver.findElement(OpenWishList).click();
    }

    public void ReturAtHomepage() {
        driver.findElement(HomePage).click();
    }

}


