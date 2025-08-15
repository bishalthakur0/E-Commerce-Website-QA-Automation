package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage extends BaseTest {

    @FindBy(id = "quantity_wanted")
    WebElement quantityInput;

    @FindBy(name = "group_1")
    WebElement sizeDropdown;

    @FindBy(xpath = "//button[@name='Submit']")
    WebElement addToCartButton;

    @FindBy(xpath = "//span[@class='ajax_block_products_total']")
    WebElement totalProductsPrice;

    @FindBy(xpath = "//span[@class='ajax_block_shipping_cost']")
    WebElement totalShippingPrice;

    @FindBy(xpath = "//span[@class='ajax_block_total']")
    WebElement totalPrice;

    @FindBy(xpath = "//a[@title='Proceed to checkout']")
    WebElement proceedToCheckoutButton;

    public ProductDetailsPage() {
        PageFactory.initElements(driver, this);
    }

    public void setQuantity(String quantity) {
        quantityInput.clear();
        quantityInput.sendKeys(quantity);
    }

    public void selectSize(String size) {
        // Assuming size is selected via a dropdown, need to implement Select class
        // new Select(sizeDropdown).selectByVisibleText(size);
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public String getTotalProductsPrice() {
        return totalProductsPrice.getText();
    }

    public String getTotalShippingPrice() {
        return totalShippingPrice.getText();
    }

    public String getTotalPrice() {
        return totalPrice.getText();
    }

    public OrderSummaryPage clickProceedToCheckout() {
        proceedToCheckoutButton.click();
        return new OrderSummaryPage();
    }
}