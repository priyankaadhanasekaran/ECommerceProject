package com.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;

public class OrderPage extends BasePage {

    @FindBy(id = "name") private WebElement nameInput;
    @FindBy(id = "country") private WebElement countryInput;
    @FindBy(id = "city") private WebElement cityInput;
    @FindBy(id = "card") private WebElement cardInput;
    @FindBy(id = "month") private WebElement monthInput;
    @FindBy(id = "year") private WebElement yearInput;
    @FindBy(xpath = "//button[text()='Purchase']") private WebElement purchaseBtn;

    public OrderPage(WebDriver driver) { super(driver); }

    public void placeOrder(String name, String country, String city, String card, String month, String year) {
        nameInput.clear(); nameInput.sendKeys(name);
        countryInput.clear(); countryInput.sendKeys(country);
        cityInput.clear(); cityInput.sendKeys(city);
        cardInput.clear(); cardInput.sendKeys(card);
        monthInput.clear(); monthInput.sendKeys(month);
        yearInput.clear(); yearInput.sendKeys(year);
        purchaseBtn.click();
    }
}
