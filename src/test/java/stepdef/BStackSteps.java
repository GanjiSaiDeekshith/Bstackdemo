package stepdef;
 
import hooks.Hooks;

import io.cucumber.java.en.*;

import org.openqa.selenium.WebDriver;

import org.testng.Assert;

import pages.AuthPage;

import pages.CheckoutPage;

import pages.HomePage;

import utils.ConfigReader;
 
public class BStackSteps {
 
    WebDriver driver = Hooks.getDriver();

    HomePage homePage = new HomePage(driver);

    AuthPage authPage = new AuthPage(driver);

    CheckoutPage checkoutPage = new CheckoutPage(driver);
 
    @Given("I navigate to the BStackDemo homepage")

    public void navigateToHome() {

        driver.get(ConfigReader.getProperty("url"));

    }
 
    // Scenario 1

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

        Thread.sleep(1000); // Wait for React cart drawer animation

        Assert.assertTrue(homePage.cartDrawer.isDisplayed(), "Cart drawer did not open.");

    }
 
    // Scenario 2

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

        Assert.assertTrue(checkoutPage.firstNameError.isDisplayed(), "Shipping validation bypassed incorrectly.");

    }
 
    // Scenario 3

    @When("I sort the products by {string}")

    public void sortProducts(String sortType) throws InterruptedException {

        homePage.sortProducts(sortType);

        Thread.sleep(1500); // Wait for DOM to update

    }
 
    @Then("the products should be displayed in ascending price order")

    public void verifyAscendingOrder() {

        if(homePage.productPrices.size() >= 2) {

            double firstPrice = Double.parseDouble(homePage.productPrices.get(0).getText());

            double secondPrice = Double.parseDouble(homePage.productPrices.get(1).getText());

            Assert.assertTrue(firstPrice <= secondPrice, "Products are not sorted lowest to highest.");

        }

    }
 
    // Scenario 4

    @When("I click on the Sign In link")

    public void clickSignIn() {

        homePage.signInLink.click();

    }
 
    @And("I attempt to login with the following credentials:")

    public void loginWithDataTables(io.cucumber.datatable.DataTable dataTable) {

        java.util.List<java.util.Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        for (java.util.Map<String, String> row : data) {

            String username = row.get("username");

            String password = row.get("password");

            String expectedStatus = row.get("status");

            authPage.login(username, password);

            if (expectedStatus.equals("failure")) {

                Assert.assertTrue(authPage.errorMsg.isDisplayed(), "Error message missing for locked out user.");

            } else {

                Assert.assertTrue(homePage.logoutLink.isDisplayed(), "Login failed for valid user.");

                homePage.logoutLink.click(); 

                homePage.signInLink.click(); 

            }

        }

    }
 
    @Then("the system should process the logins accordingly")

    public void verifyLoginsProcessed() {

        // Assertions handled in the loop above

    }
 
    // Scenario 5

    @And("I close the cart drawer")

    public void closeCart() {

        homePage.closeCartBtn.click();

    }
 
    @Then("the cart should display exactly {int} distinct items")

    public void verifyCartCount(int expectedCount) {

        Assert.assertEquals(homePage.getCartItemCount(), expectedCount, "Cart item count mismatch.");

    }
 
    // Scenario 6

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

        Assert.assertTrue(checkoutPage.confirmationMsg.isDisplayed(), "Order confirmation failed.");

    }
 
    // Scenario 7

    @And("I login with valid credentials")

    public void loginWithValidCreds() {

        authPage.login(ConfigReader.getProperty("validUsername"), ConfigReader.getProperty("validPassword"));

    }
 
    @And("I click the Logout link")

    public void clickLogout() {

        homePage.logoutLink.click();

    }
 
    @Then("the Sign In link should be visible again")

    public void verifySignInVisible() {

        Assert.assertTrue(homePage.signInLink.isDisplayed(), "Logout failed.");

    }

}
 