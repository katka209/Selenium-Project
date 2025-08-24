package HomePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

public class HomePage {
    static WebDriver driver;
    By TrendingStyles = By.linkText("Trending Styles");
    By searchOption = By.id("search");
    By searchButton = By.xpath("//*[@id='masthead']/div[1]/div[1]/form/div/div[3]/button");
    String ContactPageFind = "https://electro.madrasthemes.com/contact-v1/";
    String FirstProductInCart="Purple Solo 2 Wireless";
    String SecondProductInCart="White Solo 2 Wireless";


    public HomePage(String firstProductInCart) {
        FirstProductInCart = firstProductInCart;
    }

    public HomePage(String firstProductInCart, String secondProductInCart) {
        FirstProductInCart = firstProductInCart;
        SecondProductInCart = secondProductInCart;
    }


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void GoOnTrendingStyles() {
        driver.findElement(TrendingStyles).click();
    }

    public void SearchProduct() {
        driver.findElement(searchOption).sendKeys(FirstProductInCart);

    }

    public void EnterSearch() {
        driver.findElement(searchButton).click();

    }

    public void ContactPage() {
        driver.navigate().to("https://electro.madrasthemes.com/contact-v1/");
    }
    public ArrayList<String>ProductInCart () {
        ArrayList<String> MyCart = new ArrayList<String>(4);
        MyCart.add(FirstProductInCart);
        MyCart.add(SecondProductInCart);


        if (!FirstProductInCart.isEmpty()) {
            MyCart.add(FirstProductInCart);
        }
        if (!SecondProductInCart.isEmpty()) {

            MyCart.add(SecondProductInCart);
        }

        return MyCart;
        }


}