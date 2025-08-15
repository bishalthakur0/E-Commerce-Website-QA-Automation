package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderSummaryPage extends BaseTest {

    @FindBy(xpath = "//p[@class='product-name']/a")
    WebElement productName;

    @FindBy(id = "total_product")
    WebElement totalProducts;

    @FindBy(id = "total_shipping")
    WebElement totalShipping;

    @FindBy(id = "total_price")
    WebElement totalAmount;

    @FindBy(xpath = "//a[@title='Proceed to checkout']")
    WebElement proceedToCheckoutButton;

    public OrderSummaryPage() {
        PageFactory.initElements(driver, this);
    }

    public String getProductName() {
        return productName.getText();
    }

    public String getTotalProductsPrice() {
        return totalProducts.getText();
    }

    public String getTotalShippingPrice() {
        return totalShipping.getText();
    }

    public String getTotalAmount() {
        return totalAmount.getText();
    }

    public AddressPage clickProceedToCheckout() {
        proceedToCheckoutButton.click();
        return new AddressPage();
    }
}