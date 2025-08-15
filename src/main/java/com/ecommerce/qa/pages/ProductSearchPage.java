package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductSearchPage extends BaseTest {

    @FindBy(xpath = "//ul[contains(@class,'product_list')]//a[@class='product-name']")
    List<WebElement> productTitles;

    @FindBy(xpath = "//p[@class='alert alert-warning']")
    WebElement noResultsMessage;

    public ProductSearchPage() {
        PageFactory.initElements(driver, this);
    }

    public int getNumberOfProductResults() {
        return productTitles.size();
    }

    public boolean isProductDisplayed(String productName) {
        for (WebElement productTitle : productTitles) {
            if (productTitle.getText().toLowerCase().contains(productName.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public String getNoResultsMessage() {
        return noResultsMessage.getText();
    }

    public ProductDetailsPage clickOnProduct(String productName) {
        for (WebElement productTitle : productTitles) {
            if (productTitle.getText().toLowerCase().contains(productName.toLowerCase())) {
                productTitle.click();
                break;
            }
        }
        return new ProductDetailsPage();
    }
}