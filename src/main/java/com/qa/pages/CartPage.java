package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(xpath = "//button[text()='Place Order']") private WebElement placeOrderBtn;
    @FindBy(id = "totalp") private WebElement totalPrice;
    @FindBy(xpath = "//tr/td[2]")
    List<WebElement> cartItemTitles;
    public CartPage(WebDriver driver) { super(driver); }

    public boolean isProductInCart(String title) {
        try {
            WebElement cell = driver.findElement(By.xpath("//td[text()='"+title+"']"));
            return cell.isDisplayed();
        } catch (Exception e) { return false; }
    }

    public int getTotal() {
        try { return Integer.parseInt(totalPrice.getText()); } catch(Exception e){return 0;}
    }

    public void placeOrder() { placeOrderBtn.click(); }

    public void deleteProduct(String title) {
        try {
            WebElement del = driver.findElement(By.xpath("//td[text()='"+title+"']/following-sibling::td/a[text()='Delete']"));
            del.click();
        } catch (Exception e) {}
    }
    public int getCartItemCount() {
        return cartItemTitles.size();
    }
}
