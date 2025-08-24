import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;

public class ContactPage {

    WebDriver driver;
    String FirstName[] ={ "Katerina","Vesna"};
    String LastName = "Dimova";
    String Email = "katedimova@gmail.com";
    String Message = "Final project";

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    By firstNameField = By.name("wpforms[fields][0][first]");
    By lastNameField = By.name("wpforms[fields][0][last]");
    By emailField = By.name("wpforms[fields][1]");
    By messageField = By.name("wpforms[fields][2]");
    By SendMessageButton = By.xpath("//*[@id=\"wpforms-submit-5460\"]");

    public void enterFirstName() {
        driver.findElement(firstNameField).sendKeys(FirstName);
    }

    public void enterLastName() {
        driver.findElement(lastNameField).sendKeys(LastName);
    }

    public void enterEmailField() {
        driver.findElement(emailField).sendKeys(Email);
    }

    public void enterMessage() {
        driver.findElement(messageField).sendKeys(Message);
    }

    public void clickButton() {
        driver.findElement(SendMessageButton).click();
    }

}