package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressPage extends BaseTest {

    @FindBy(name = "processAddress")
    WebElement proceedToCheckoutButton;

    public AddressPage() {
        PageFactory.initElements(driver, this);
    }

    public ShippingPage clickProceedToCheckout() {
        proceedToCheckoutButton.click();
        return new ShippingPage();
    }
}