package tests.ecom;

import com.qa.base.BaseTest;
import com.qa.pages.CartPage;
import com.qa.pages.HomePage;
import com.qa.pages.ProductPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test
    public void addProductToCart() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(2000);
        home.selectProduct("Samsung galaxy s6");
        Thread.sleep(2000);
        ProductPage p = new ProductPage(driver);
        String name = p.getName();
        p.addToCart();
        Thread.sleep(2000);
        try { driver.switchTo().alert().accept(); } catch(Exception e) {}
        home.openCart();
        Thread.sleep(3000);
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.isProductInCart(name), "Added product should be in cart");
    }

    @Test
    public void removeProductFromCart() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(2000);
        home.openCart();
        Thread.sleep(1000);
        CartPage cart = new CartPage(driver);
        cart.deleteProduct("SomeProduct");
        Thread.sleep(1000);
        Assert.assertTrue(cart.getTotal() >= 0, "Cart total should be numeric");
    }
    @Test
    public void viewCartWithAddedProducts() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(2000);
        home.selectProduct("Samsung galaxy s6");
        ProductPage product = new ProductPage(driver);
        product.addToCart();
        Thread.sleep(1500);
        product.acceptAlert();
        Thread.sleep(1500);
        home.openCart();
        Thread.sleep(1500);

        CartPage cart = new CartPage(driver);
        Thread.sleep(1500);
        Assert.assertTrue(cart.isProductInCart("Samsung galaxy s6"),
                "Added product should appear in cart!");
    }
    @Test
    public void addMultipleProductsToCart() throws Exception {
        HomePage home = new HomePage(driver);
        home.goTo();
        Thread.sleep(2000);
        // Product 1
        home.selectProduct("Samsung galaxy s6");
        ProductPage p1 = new ProductPage(driver);
        Thread.sleep(2000);
        p1.addToCart();
        Thread.sleep(2000);
        p1.acceptAlert();
        Thread.sleep(1500);
        // Navigate Home
        driver.findElement(By.xpath("//a[text()='Home ']")).click();
        Thread.sleep(1500);
        // Product 2
        home.selectProduct("Nexus 6");
        ProductPage p2 = new ProductPage(driver);
        Thread.sleep(1500);
        p2.addToCart();
        Thread.sleep(1500);
        p2.acceptAlert();
        Thread.sleep(1500);
        // Go to cart
        home.openCart();
        Thread.sleep(3000);

        CartPage cart = new CartPage(driver);

        Assert.assertTrue(cart.isProductInCart("Samsung galaxy s6"), "Product 1 missing");
        Assert.assertTrue(cart.isProductInCart("Nexus 6"), "Product 2 missing");
        Assert.assertEquals(cart.getCartItemCount(), 2, "Cart should have 2 items");
    }
}
