package com.qa.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {

    @FindBy(id = "sign-username") private WebElement usernameInput;
    @FindBy(id = "sign-password") private WebElement passwordInput;
    @FindBy(xpath = "//button[text()='Sign up']") private WebElement signupButton;

    public SignupPage(WebDriver driver) { super(driver); }

    public void signup(String user, String pass) {
        usernameInput.clear(); usernameInput.sendKeys(user);
        passwordInput.clear(); passwordInput.sendKeys(pass);
        signupButton.click();
    }

    public String handleAlertAndGetText() {
        try {
            Thread.sleep(2000);
            Alert alert = driver.switchTo().alert();
            String text = alert.getText();
            alert.accept();
            return text;
        } catch (Exception e) {
            return null;
        }
    }
}
