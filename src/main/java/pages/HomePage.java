package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
 
public class HomePage extends BasePage {
 
    @FindBy(id = "signin") public WebElement signInLink;
    @FindBy(id = "logout") public WebElement logoutLink;
    @FindBy(css = ".float-cart__close-btn") public WebElement closeCartBtn;
    @FindBy(css = ".float-cart__content") public WebElement cartDrawer;
    @FindBy(css = ".buy-btn") public WebElement checkoutBtn;
    @FindBy(css = "select") public WebElement sortDropdown;
    @FindBy(css = ".val > b") public List<WebElement> productPrices;
 
    public HomePage(WebDriver driver) { super(driver); }
 

	public void filterByVendor(String vendorName) {
        driver.findElement(By.xpath("//span[text()='" + vendorName + "']")).click();
    }
 
    public void addProductToCart(String productName) {
        String xpath = "//p[text()='" + productName + "']/parent::div/following-sibling::div/div[text()='Add to cart']";
        driver.findElement(By.xpath(xpath)).click();
    }
    public void sortProducts(String sortOption) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(sortOption);
    }
 
    public int getCartItemCount() {
        return driver.findElements(By.cssSelector(".shelf-item__details")).size();
    }
}