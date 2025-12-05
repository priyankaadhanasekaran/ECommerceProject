package com.qa.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    @FindBy(id = "loginusername") private WebElement usernameInput;
    @FindBy(id = "loginpassword")
    public WebElement passwordInput;
    @FindBy(xpath = "//button[text()='Log in']") private WebElement loginButton;

    public LoginPage(WebDriver driver) { super(driver); }

    public void login(String user, String pass) {
        usernameInput.clear(); usernameInput.sendKeys(user);
        passwordInput.clear(); passwordInput.sendKeys(pass);
        loginButton.click();
    }

    public String handleAlertAndGetText() {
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
