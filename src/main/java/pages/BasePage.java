package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
 
public class BasePage {
    protected WebDriver driver;
    // --> ADDED: This makes 'wait' available to AuthPage, HomePage, CheckoutPage, etc.
    protected WebDriverWait wait;
 
    public BasePage(WebDriver driver) {
        this.driver = driver;
        // --> ADDED: Initialize the wait for 10 seconds
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
        PageFactory.initElements(driver, this);
    }
}