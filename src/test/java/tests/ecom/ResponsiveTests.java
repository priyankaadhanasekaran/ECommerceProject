package tests.ecom;

import com.qa.base.BaseTest;
import com.qa.pages.HomePage;
import org.openqa.selenium.Dimension;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;

public class ResponsiveTests extends BaseTest {

    public boolean isHorizontalScrollPresent() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        Long scrollWidth = (Long) js.executeScript("return document.documentElement.scrollWidth;");
        Long clientWidth = (Long) js.executeScript("return document.documentElement.clientWidth;");

        return scrollWidth > clientWidth;
    }

    @Test
    public void testHorizontalScrollingOnMobile() throws InterruptedException {
        // Resize to mobile resolution (iPhone X dimensions)
        driver.manage().window().setSize(new Dimension(375, 812));

        HomePage home = new HomePage(driver);
        home.goTo();
        // Allow UI to adjust
        Thread.sleep(1500);

        boolean scrolling = isHorizontalScrollPresent();

        Assert.assertFalse(scrolling,
                "Page should NOT require horizontal scrolling on mobile layout!");
    }
}
