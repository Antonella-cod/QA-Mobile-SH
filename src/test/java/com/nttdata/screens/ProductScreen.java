package com.nttdata.screens;
import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class ProductScreen extends PageObject {

    public static final By PRODUCT_GALLERY = AppiumBy.accessibilityId("test-PRODUCTS");
    public static final By CART_ICON = AppiumBy.accessibilityId("test-Cart");
    public static final By CART_BADGE = AppiumBy.accessibilityId("test-Cart");

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/mTvTitle")
    private WebElement tituloApp;


    public String getTitulo() {
      //  WebDriverWait wait = new WebDriverWait(getDriver(), 10);
       // wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.saucelabs.mydemoapp.android:id/header")));


        return tituloApp.getText();
    }




    public By getProductLocatorByName(String productName) {
        return AppiumBy.xpath("//*[@content-desc='test-Item']/android.view.ViewGroup[1]/android.widget.TextView[@content-desc='test-Item title' and @text='" + productName + "']");
    }

    public By getAddToCartButtonLocator(String productName) {
        return AppiumBy.xpath("//*[@content-desc='test-Item title' and @text='" + productName + "']/parent::*/parent::*/following-sibling::*[@content-desc='test-Add To Cart button']");
    }
}