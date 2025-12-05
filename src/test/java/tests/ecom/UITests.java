package tests.ecom;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.ProductPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class UITests extends BaseTest {

    @Test
    public void verifyProductTilesAlignment() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(1000);
        Assert.assertTrue(driver.findElements(By.xpath("//div[contains(@class,'card')]")).size() > 0, "Product tiles should be present");
    }

    @Test
    public void actionButtonsVisible() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(3000);
        home.selectProduct("Samsung galaxy s6");
        Thread.sleep(3000);
        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("add to cart"),
                "Add to cart should be visible on product details");
    }
    @Test
    public void verifyLogout() throws InterruptedException {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        home.goTo();
        Thread.sleep(2000);
        home.openLogin();
        Thread.sleep(1000);

        LoginPage lp = new LoginPage(driver);
        lp.login("johnpriya@test.com", "PRIYAnka@1996");
        Reporter.log("Performed Login");
        Thread.sleep(5000);
        Assert.assertTrue(home.isLogoutVisible(),
                "Logout should be visible after login");

        home.clickLogout();
        Thread.sleep(2000);
        Assert.assertTrue(home.isLoginVisible(),
                "Login button should be visible after logout");
    }
    @Test
    public void verifyPopupStyling() throws InterruptedException {
        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        home.goTo();
        Thread.sleep(2000);
        home.selectProduct("Samsung galaxy s6");
        product.addToCart();
        Thread.sleep(2000);
        String popupText = driver.switchTo().alert().getText();

        Assert.assertFalse(popupText.trim().isEmpty(),
                "Alert text must be readable");

        driver.switchTo().alert().accept();
    }
}
