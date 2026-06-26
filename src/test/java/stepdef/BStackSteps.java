package stepdef;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.AuthPage;
import pages.CheckoutPage;
import pages.HomePage;
import utils.ConfigReader;

public class BStackSteps {

    WebDriver driver = Hooks.getDriver();

    HomePage homePage = new HomePage(driver);
    AuthPage authPage = new AuthPage(driver);
    CheckoutPage checkoutPage = new CheckoutPage(driver);

    // =============================
    // Common
    // =============================
    @Given("I navigate to the BStackDemo homepage")
    public void navigateToHome() {
        driver.get(ConfigReader.getProperty("url"));
    }

    // =============================
    // Scenario 1
    // =============================
    @When("I filter products by vendor {string}")
    public void filterProducts(String vendor) {
        homePage.filterByVendor(vendor);
    }

    @And("I add {string} to the cart")
    public void addToCart(String product) {
        homePage.addProductToCart(product);
    }

    @Then("the cart drawer should open and display the product")
    public void verifyCartOpens() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(homePage.cartDrawer.isDisplayed());
    }

    // =============================
    // Scenario 2 (Checkout Validation)
    // =============================
    @And("I click the Checkout button")
    public void clickCheckout() {
        homePage.checkoutBtn.click();
    }

    @And("I submit the shipping form without filling in mandatory details")
    public void submitEmptyForm() {
        checkoutPage.clickSubmit();
    }

    @Then("I should see validation errors for required shipping fields")
    public void verifyShippingErrors() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement firstName = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("firstNameInput"))
        );

        Boolean isValid = (Boolean) ((JavascriptExecutor) driver)
            .executeScript("return arguments[0].checkValidity();", firstName);

        if (!isValid) {
            System.out.println("Validation error displayed");
        } else {
            throw new AssertionError("Validation not displayed");
        }
    }

    // =============================
    // Scenario 3 (Sorting)
    // =============================
    @When("I sort the products by {string}")
    public void sortProducts(String sortType) throws InterruptedException {
        homePage.sortProducts(sortType);
        Thread.sleep(1500);
    }

    @Then("the products should be displayed in ascending price order")
    public void verifyAscendingOrder() {
        if (homePage.productPrices.size() >= 2) {

            double firstPrice = Double.parseDouble(homePage.productPrices.get(0).getText());
            double secondPrice = Double.parseDouble(homePage.productPrices.get(1).getText());

            Assert.assertTrue(firstPrice <= secondPrice);
        }
    }

    // =============================
    // Scenario 4 (DataTable Login) ✅ FIXED
    // =============================
    @When("I click on the Sign In link")
    public void clickSignIn() {
        homePage.signInLink.click();
    }

    @And("I attempt to login with the following credentials:")
    public void loginWithDataTables(DataTable dataTable) {

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : data) {

            String username = row.get("username");
            String password = row.get("password");
            String status = row.get("status");

            // ✅ Reload page each iteration
            driver.get("https://bstackdemo.com/");
            driver.findElement(By.id("signin")).click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // ✅ Use dropdowns (correct for this app)
            wait.until(ExpectedConditions.elementToBeClickable(By.id("username"))).click();
            driver.findElement(By.xpath("//div[text()='" + username + "']")).click();

            driver.findElement(By.id("password")).click();
            driver.findElement(By.xpath("//div[text()='" + password + "']")).click();

            driver.findElement(By.id("login-btn")).click();

            // ✅ FINAL FIX HERE
            if (status.equals("success")) {

                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[text()='Logout']")
                ));

            } else {

                // ✅ NO error message exists → check login popup remains
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("username")
                ));
            }
        }
    }

    @Then("the system should process the logins accordingly")
    public void verifyLoginsProcessed() {
        // Already validated above
    }

    // =============================
    // Scenario 5
    // =============================
    @And("I close the cart drawer")
    public void closeCart() {
        homePage.closeCartBtn.click();
    }

    @Then("the cart should display exactly {int} distinct items")
    public void verifyCartCount(int expectedCount) {
        Assert.assertEquals(homePage.getCartItemCount(), expectedCount);
    }

    // =============================
    // Scenario 6
    // =============================
    @And("I fill in valid shipping details")
    public void fillValidShipping() {
        checkoutPage.fillShippingDetails();
    }

    @And("I click the Submit button")
    public void clickSubmit() {
        checkoutPage.clickSubmit();
    }

    @Then("I should see a successful order confirmation message")
    public void verifyOrderConfirmation() {
        Assert.assertTrue(checkoutPage.confirmationMsg.isDisplayed());
    }

    // =============================
    // Scenario 7
    // =============================
    @And("I login with valid credentials")
    public void loginWithValidCreds() {
        authPage.login(
            ConfigReader.getProperty("validUsername"),
            ConfigReader.getProperty("validPassword")
        );
    }

    @When("I click the Logout link")
    public void clickLogout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement logoutBtn = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Logout']"))
        );

        logoutBtn.click();
    }

    @Then("the Sign In link should be visible again")
    public void verifySignInVisible() {
        Assert.assertTrue(homePage.signInLink.isDisplayed());
    }
}
