package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
 
public class CheckoutPage extends BasePage {
 
    @FindBy(id = "firstNameInput") public WebElement firstNameInput;
    @FindBy(id = "lastNameInput") public WebElement lastNameInput;
    @FindBy(id = "addressLine1Input") public WebElement addressInput;
    @FindBy(id = "provinceInput") public WebElement stateInput;
    @FindBy(id = "postCodeInput") public WebElement zipInput;
    @FindBy(id = "checkout-shipping-continue") public WebElement submitBtn;
    @FindBy(id = "firstNameInput-help") public WebElement firstNameError;
    @FindBy(id = "confirmation-message") public WebElement confirmationMsg;
 
    public CheckoutPage(WebDriver driver) { super(driver); }
 
    public void fillShippingDetails() {
        firstNameInput.sendKeys("John");
        lastNameInput.sendKeys("Doe");
        addressInput.sendKeys("123 Main St");
        stateInput.sendKeys("CA");
        zipInput.sendKeys("90210");
    }
 
    public void clickSubmit() {
        submitBtn.click();
    }
}
