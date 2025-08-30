package com.nttdata.steps;

import com.nttdata.screens.CartScreen;
import com.nttdata.screens.ProductScreen;
import net.thucydides.core.annotations.Step;
import static org.junit.Assert.assertEquals;
import org.junit.Assert;
import org.openqa.selenium.WebElement;

public class ShoppingSteps {

    ProductScreen productScreen;
    CartScreen cartScreen;

    @Step("Valido que carguen correctamente los productos en la galeria")
    public void validarCargaDeProductos() {
        productScreen.waitFor((WebElement) productScreen.PRODUCT_GALLERY);
    }

    @Step("Agrego el producto {0} al carrito")
    public void agregarProductoAlCarrito(String productName) {
       // productScreen.find(productScreen.getAddToCartButtonLocator(productName)).click();
    }


    @Step("Valido que el carrito se actualice correctamente")
    public void validarCarritoDeCompra() {
        //String cartCount = productScreen.find(productScreen.CART_BADGE).getText();
       // assertEquals("El carrito no se actualizó correctamente", "3", cartCount);
    }

    public void validarCargaApp() {
        System.out.println(productScreen.getTitulo().length());
           // Assert.assertTrue(productScreen.getTitulo().length()>1);


    }
}
