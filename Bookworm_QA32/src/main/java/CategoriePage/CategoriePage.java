package CategoriePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoriePage {
    static WebDriver driver;
    //Navigate to Categories Page,
    By CategoriesOption = By.linkText("Categories");
    // Pick a book from Categories Page
    By SelectProduct = By.linkText("Camino Winds");
    //add it to Wishlist
    By AddToWishList = By.linkText("Add to wishlist");
    //Add a book to the cart
    By AddBookInCart = By.name("add-to-cart");
    // Pick a book from Categories Page
    By SelectProduct2=By.linkText("Dark Matter: A Mind-Blowing Twisted Thriller");



    //Navigate to Wishlist (by clicking on the heart icon from the header)
    By WishlistLink = By.cssSelector("#site-header > div.topbar.border-bottom > div > div > div > ul > li.nav-item.d-none.d-md-block.font-size-4 > a > i");

    public CategoriePage(By categoriesOption) {
        CategoriesOption = categoriesOption;
    }

    public CategoriePage(WebDriver driver) {
        this.driver = driver;
    }

    //Navigate to Categories Page,
    public void NavigateToCategories() {
        driver.findElement(CategoriesOption).click();
    }

    // Pick a book from Categories Page
    public void SelectFavoriteBook() {
        driver.findElement(SelectProduct).click();
    }

    //add it to Wishlist
    public void AddFavoriteBook() {
        driver.findElement(AddToWishList).click();

    }

    //Navigate to Wishlist (by clicking on the heart icon from the header)
    public void HeartButton_Wishlist() {
        driver.findElement(WishlistLink).click();
    }
    //Add a book to the cart
    public void AddInCartButton (){
        driver.findElement(AddBookInCart).click();
    }
    // Pick a book from Categories Page
    public void AddBookInCart (){
        driver.findElement(SelectProduct2).click();
    }


    }

