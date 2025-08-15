package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderConfirmationPage extends BaseTest {

    @FindBy(xpath = "//p[@class='cheque-indent']/strong")
    WebElement orderConfirmationMessage;

    public OrderConfirmationPage() {
        PageFactory.initElements(driver, this);
    }

    public String getOrderConfirmationMessage() {
        return orderConfirmationMessage.getText();
    }
}