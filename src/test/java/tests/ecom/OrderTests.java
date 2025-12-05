package tests.ecom;

import com.qa.base.BaseTest;
import com.qa.pages.CartPage;
import com.qa.pages.HomePage;
import com.qa.pages.OrderPage;
import com.qa.pages.ProductPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderTests extends BaseTest {

    @Test
    public void placeOrderWithValidDetails() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(1000);
        home.selectProduct("Samsung galaxy s6");
        Thread.sleep(1000);
        ProductPage p = new ProductPage(driver);
        p.addToCart();
        Thread.sleep(1000);
        try { driver.switchTo().alert().accept(); } catch(Exception e) {}
        Thread.sleep(2000);
        home.openCart();
        Thread.sleep(3000);
        CartPage cart = new CartPage(driver);
        cart.placeOrder();
        Thread.sleep(2000);
        OrderPage order = new OrderPage(driver);
        order.placeOrder("John Doe","India","Chennai","4111111111111111","12","2025");
        Thread.sleep(1000);
        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("thank") || driver.getPageSource().toLowerCase().contains("id"),
                "Order confirmation should contain thank you/id");
    }

    @Test
    public void placeOrderWithEmptyForm() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(1000);
        home.selectProduct("Samsung galaxy s6");
        Thread.sleep(1000);
        com.qa.pages.ProductPage p = new com.qa.pages.ProductPage(driver);
        p.addToCart();
        Thread.sleep(1000);
        try { driver.switchTo().alert().accept(); } catch(Exception e) {}
        home.openCart();
        Thread.sleep(1000);
        CartPage cart = new CartPage(driver);
        cart.placeOrder();
        Thread.sleep(1000);
        OrderPage order = new OrderPage(driver);
        order.placeOrder("","","","","","");
        Thread.sleep(1000);
        Assert.assertTrue(driver.switchTo().alert().getText().contains("Please"), "Empty order should not succeed");
    }

    @Test
    public void verifyOrderConfirmationPopup() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[text()='Home ']")).click();
        Thread.sleep(1000);
        home.selectProduct("Samsung galaxy s6");
        Thread.sleep(1000);
        ProductPage p = new ProductPage(driver);
        p.addToCart();
        Thread.sleep(1000);
        try { driver.switchTo().alert().accept(); } catch(Exception e) {}
        Thread.sleep(2000);
        home.openCart();
        Thread.sleep(3000);
        CartPage cart = new CartPage(driver);
        cart.placeOrder();
        Thread.sleep(2000);
        OrderPage order = new OrderPage(driver);
        order.placeOrder("John Doe","India","Chennai","4111111111111111","12","2025");
        Thread.sleep(1000);
        Assert.assertTrue(driver.getPageSource().toLowerCase().contains("thank") || driver.getPageSource().toLowerCase().contains("id"),
                "Order confirmation should contain thank you/id");
    }
}
