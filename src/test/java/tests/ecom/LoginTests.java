package tests.ecom;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void loginWithValidCredentials() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.openLogin();
        Thread.sleep(1000);
        LoginPage lp = new LoginPage(driver);
        lp.login("johnpriya@test.com", "PRIYAnka@1996");
        Thread.sleep(2000);
        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("logout") || driver.getPageSource().toLowerCase().contains("welcome"),
                "Expected user to be logged in");
        Reporter.log("Expected user to be logged in - verified successfully");
    }

    @Test
    public void loginWithIncorrectPassword() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.openLogin();
        Thread.sleep(2000);
        LoginPage lp = new LoginPage(driver);
        lp.login("johnpriya@test.com", "PRIYAnka@19");
        Reporter.log("Performed Login");
        Thread.sleep(3000);
        Assert.assertTrue(driver.switchTo().alert().getText().toLowerCase().contains("wrong password") ,
                "Expected an error message for incorrect password");
        Reporter.log("Expected an error message for incorrect password- verified successfully");
    }
    @Test
    public void loginWithEmptyFields() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.openLogin();

        Thread.sleep(500);

        LoginPage lp = new LoginPage(driver);
        lp.login("", "");

        Thread.sleep(500);
        String msg = lp.handleAlertAndGetText();

        Assert.assertNotNull(msg, "Alert should appear!");
        Assert.assertTrue(msg.toLowerCase().contains("fill") || msg.toLowerCase().contains("required"),
                "Expected validation message for empty fields!");
    }


    @Test
    public void loginWithInvalidEmailFormat() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.openLogin();

        Thread.sleep(500);

        LoginPage lp = new LoginPage(driver);
        lp.login("user.com", "anything");

        Thread.sleep(500);
        String msg = lp.handleAlertAndGetText();

        Assert.assertEquals(msg, "Wrong password.");
    }


    @Test
    public void verifyPasswordFieldIsMasked() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        home.openLogin();
        Thread.sleep(500);

        LoginPage lp = new LoginPage(driver);

        String fieldType = lp.passwordInput.getAttribute("type");

        Assert.assertEquals(
                fieldType,
                "password",
                "Password input field must hide characters (type=password)"
        );
    }
}
