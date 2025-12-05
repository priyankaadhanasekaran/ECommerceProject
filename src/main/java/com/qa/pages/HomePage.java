package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class HomePage extends BasePage {

    @FindBy(id = "login2") private WebElement loginLink;
    @FindBy(id = "signin2") private WebElement signupLink;
    @FindBy(id = "cartur") private WebElement cartLink;
    @FindBy(xpath = "//a[text()='Home ']") private WebElement homeLink;
    @FindBy(id = "itemc") private WebElement categories; // container
    @FindBy(xpath = "//a[@class='hrefch']")
    List<WebElement> productLinks;
    @FindBy(xpath = "//a[contains(text(),'Contact')]")
    private WebElement contactLink;
    public HomePage(WebDriver driver) { super(driver); }
    public void goTo() { driver.get("https://www.demoblaze.com/"); }

    public void openLogin() { loginLink.click(); }

    public void openSignup() { signupLink.click(); }

    public void openCart() { cartLink.click(); }

    public void clickHome() { homeLink.click(); }

    public void selectProduct(String productName) {
        for (WebElement product : productLinks) {
            if (product.getText().equalsIgnoreCase(productName.toLowerCase())) {
                product.click();
                break;
            }
        }
    }

    public void clickCartNav() { cartLink.click(); }
    public void clickContact() { contactLink.click(); }
    @FindBy(id = "logout2")
    private WebElement logoutLink;


    @FindBy(xpath = "//a[@class='btn btn-success btn-lg']")
    private WebElement addToCartBtn;

    public void clickLogout() {
        logoutLink.click();
    }

    public boolean isLogoutVisible() {
        return logoutLink.isDisplayed();
    }

    public boolean isLoginVisible() {
        return loginLink.isDisplayed();
    }

    public boolean isAddToCartVisible() {
        return addToCartBtn.isDisplayed();
    }

}
