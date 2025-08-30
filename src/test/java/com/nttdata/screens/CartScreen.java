package com.nttdata.screens;
import io.appium.java_client.AppiumBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
public class CartScreen extends PageObject {
    public static final By CART_ITEM_TITLE = AppiumBy.accessibilityId("test-Item title");


    public By getProductTitleInCart(String productName) {
        return AppiumBy.xpath("//*[@content-desc='test-Item title' and @text='" + productName + "']");
    }
}
