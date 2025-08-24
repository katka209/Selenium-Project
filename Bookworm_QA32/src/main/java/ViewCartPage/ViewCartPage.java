package ViewCartPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ViewCartPage {
    static WebDriver driver;

    //View cart
    By OpenCart = By.cssSelector("#site-header > div.topbar.border-bottom > div > div > div > ul > li.nav-item.d-block");
    //proceed to Checkout
    By ProceedToCheckout = By.xpath("//*[@id='mCSB_21_container']/div/div/div[2]/div/div/div/div[3]/a[2]");
    //First name field locator
    By FirstName = By.name("billing_first_name");
    //Last name field locator
    By LastName = By.name("billing_last_name");
    //Company field locator
    By Company = By.name("billing_company");
//Address field locator

    By Address = By.name("billing_address_1");
    //City field locator
    By City = By.name("billing_city");
    //State field locator
    By State = By.name("billing_state");
    //Postcode field locator
    By Postcode = By.name("billing_postcode");
    //Phone field locator
    By Phone = By.name("billing_phone");
    //email field locator
    By email = By.name("billing_email");
    //Ship to new address button  locator
    By ShipToNewAdrress = By.name("ship_to_different_address");
    //Shipping First name field locator
    By ShippingFirstName = By.name("shipping_first_name");
    //Shipping Last name field locator
    By ShippingLastName = By.name("shipping_last_name");
    //Shipping Company field locator
    By ShippingCompany = By.name("shipping_company");
    //Shipping Address field locator
    By ShippingAddress = By.name("shipping_address_1");
    //Shipping City field locator
    By ShippingCity = By.name("shipping_city");
    //Shipping Postcode field locator
    By ShippingPostcode = By.name("shipping_postcode");
    //Comments field locator
    By Comments = By.name("order_comments");
    //Place order button locator
    By PlaceOrderButton = By.name("woocommerce_checkout_place_order");

    public ViewCartPage(WebDriver driver) {
        this.driver = driver;
    }

    //View cart
    public void ViewMyCart() {
        driver.findElement(OpenCart).click();
    }

    //proceed to Checkout
    public void ProceedToCheckoutButton() {
        driver.findElement(ProceedToCheckout).click();
    }

    // Fill in the checkout form
    public void FillCheckoutForm() {
        //Fill First name field
        driver.findElement(FirstName).sendKeys("Katerina");
        //Fill Last name field
        driver.findElement(LastName).sendKeys("Dimova");
        //Fill Company field
        driver.findElement(Company).sendKeys("Brainster");
        //Fill Address field
        driver.findElement(Address).sendKeys("Saraevska 16");
        //Fill City field
        driver.findElement(City).sendKeys("Veles");


    }

    public void FillCheckOut2() {
        //Fill State field
        driver.findElement(State).sendKeys("Macedonia");
        //Fill Postcode field
        driver.findElement(Postcode).sendKeys("1400");
        //Fill Phone field
        driver.findElement(Phone).sendKeys("070333333");
        //Fill email field
        driver.findElement(email).sendKeys("KatDimova123@gmail.com");
    }

    public void ShipToNewAdrress() {
        //Ship to a different address button click
        driver.findElement(ShipToNewAdrress).click();
        //Fill First name field
        driver.findElement(ShippingFirstName).sendKeys("Petar");
        //Fill Last name field
        driver.findElement(ShippingLastName).sendKeys("Dimov");
        //Fill Company field
        driver.findElement(ShippingCompany).sendKeys("Sparkasse");
        //Fill Address field
        driver.findElement(ShippingAddress).sendKeys("Belgradska 47");
        //Fill City field
        driver.findElement(ShippingCity).sendKeys("Skopje");
        //Fill Postcode field
        driver.findElement(ShippingPostcode).sendKeys("12345-1234");
        //Fill Coment field
        driver.findElement(Comments).sendKeys("Please send till 31.12");
    }

    public void PlaceOrder() {
        //place an order,
        driver.findElement(PlaceOrderButton).click();
    }
    //Negative scenario
  public void NegativeScenario (){
      driver.findElement(FirstName).sendKeys("abcdefgHIJKLMNOP!@#$%^&*(");
      //Fill Last name field
      driver.findElement(LastName).sendKeys("abcdefgHIJKLMNOP!@#$%^&*(");
      //Fill Company field
      driver.findElement(Company).sendKeys("abcdefgHIJKLMNOP!@#$%^&*(");
      //Fill Address field
      driver.findElement(Address).sendKeys("abcdefgHIJKLMNOP!@#$%^&*(");
      //Fill City field
      driver.findElement(City).sendKeys("abcdefgHIJKLMNOP!@#$%^&*(");

  }
  public void negative2 (){
      driver.findElement(State).sendKeys("abcdefgHIJKLMNOP!@#$%^&*(");
      //Fill Postcode field
      driver.findElement(Postcode).sendKeys("111111111111111111111111111111111111111111111111111111111111111111111111111");
      //Fill Phone field
      driver.findElement(Phone).sendKeys("######0000000000000000");
      //Fill email field
      driver.findElement(email).sendKeys("KatDimov12@gmail.c");
  }
}