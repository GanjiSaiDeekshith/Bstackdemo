package pages;


import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.support.ui.ExpectedConditions;
 
public class AuthPage extends BasePage {
 
    // Locators for the clickable dropdown containers

    @FindBy(id = "username") public WebElement usernameDropdown;

    @FindBy(id = "password") public WebElement passwordDropdown;

    @FindBy(id = "login-btn") public WebElement loginBtn;

    @FindBy(css = ".api-error") public WebElement errorMsg;
 
    public AuthPage(WebDriver driver) { super(driver); }
 
    public void login(String username, String password) {

        // 1. Click to open the username dropdown menu

        usernameDropdown.click();

        // 2. Wait for the specific username text to appear in the list, then click it

        WebElement userOption = wait.until(ExpectedConditions.elementToBeClickable(

            By.xpath("//div[text()='" + username + "']")

        ));

        userOption.click();

        // 3. Click to open the password dropdown menu

        passwordDropdown.click();

        // 4. Wait for the specific password text to appear in the list, then click it

        WebElement passOption = wait.until(ExpectedConditions.elementToBeClickable(

            By.xpath("//div[text()='" + password + "']")

        ));

        passOption.click();

        // 5. Submit the login form

        loginBtn.click();

    }

}
 