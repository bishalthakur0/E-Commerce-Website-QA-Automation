package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.pages.*;
import com.ecommerce.qa.util.TestUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AddToCartCheckoutTest extends BaseTest {

    HomePage homePage;
    ProductSearchPage productSearchPage;
    ProductDetailsPage productDetailsPage;
    OrderSummaryPage orderSummaryPage;
    AddressPage addressPage;
    ShippingPage shippingPage;
    PaymentPage paymentPage;
    OrderConfirmationPage orderConfirmationPage;

    public AddToCartCheckoutTest() {
        super();
    }

    @BeforeMethod
    public void setUp() {
        setup("chrome");
        homePage = new HomePage(driver);
    }

    @DataProvider(name = "getProductData")
    public Object[][] getProductData() {
        Object data[][] = TestUtil.getTestData("Product");
        return data;
    }

    @Test(priority = 1, dataProvider = "getProductData")
    public void addProductToCartAndCheckoutTest(String productName, String quantity, String size) {
        productSearchPage = homePage.searchProduct(productName);
        productDetailsPage = productSearchPage.clickOnProduct(productName);

        productDetailsPage.setQuantity(quantity);
        // productDetailsPage.selectSize(size); // Uncomment if size selection is needed
        productDetailsPage.clickAddToCart();

        orderSummaryPage = productDetailsPage.clickProceedToCheckout();

        // Assertions for Order Summary Page
        Assert.assertTrue(orderSummaryPage.getProductName().contains(productName), "Product name mismatch on order summary");
        // Add more assertions for price, shipping, total if needed

        addressPage = orderSummaryPage.clickProceedToCheckout();
        shippingPage = addressPage.clickProceedToCheckout();

        shippingPage.agreeToTermsOfService();
        paymentPage = shippingPage.clickProceedToCheckout();

        orderConfirmationPage = paymentPage.selectPayByBankWire(); // Or selectPayByCheck()

        String confirmationMessage = orderConfirmationPage.getOrderConfirmationMessage();
        Assert.assertTrue(confirmationMessage.contains("Your order on My Store is complete."), "Order confirmation message mismatch");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}