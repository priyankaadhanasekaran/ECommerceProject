package com.qa.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    @FindBy(css = ".name") private WebElement productName;
    @FindBy(css = ".price") private WebElement productPrice;
    @FindBy(xpath = "//a[text()='Add to cart']") private WebElement addToCartButton;

    public ProductPage(WebDriver driver) { super(driver); }

    public String getName() { try { return productName.getText(); } catch(Exception e){return "";} }

    public String getPrice() { try { return productPrice.getText(); } catch(Exception e){return "";} }

    public void addToCart() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        addToCartButton.click();
    }
    public String acceptAlert() {
        try {
            Thread.sleep(2000);
            Alert alert = driver.switchTo().alert();
            String msg = alert.getText();
            alert.accept();
            return msg;
        } catch (Exception e) {
            return null;
        }
    }
}
