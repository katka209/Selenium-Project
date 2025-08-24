package WishlistPage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class WishlistPage {
    static WebDriver driver;
    // edit the title
    By EditTitle = By.id("yith-wcwl-icon-pencil-outline");
    //Click on opened title field
   By ClickonOK=By.id("yith-wcwl-icon-check");


    public WishlistPage(WebDriver driver) {
        this.driver = driver;

    }

    //  edit the title
    public void ClickOnPencil() {
        driver.findElement(EditTitle).click();
    }
    //Click on OK Button

    public void EnterNewTitle (){
        driver.findElement(ClickonOK).click();
    }


    }


