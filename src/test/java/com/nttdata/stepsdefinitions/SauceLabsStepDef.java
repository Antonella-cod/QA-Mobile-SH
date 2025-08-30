package com.nttdata.stepsdefinitions;

import com.nttdata.steps.ShoppingSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

import java.sql.DriverManager;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertNotNull;



    public class SauceLabsStepDef {

        @Steps
        ShoppingSteps shoppingSteps;

        @Given("estoy en la aplicacion de SauceLabs")
        public void estoyEnLaAplicacionDeSauceLabs() {
           shoppingSteps.validarCargaApp();
        }

        @Given("valido que carguen correctamente los productos en la galeria")
        public void validoQueCarguenLosProductos() {
            shoppingSteps.validarCargaDeProductos();
        }

        @When("agrego {int} del siguiente producto {string}")
        public void agregoProductoAlCarrito(int unidades, String producto) {
            for (int i = 0; i < unidades; i++) {
                shoppingSteps.agregarProductoAlCarrito(producto);
            }
        }

        @Then("valido el carrito de compra actualice correctamente")
        public void validoElCarritoDeCompra() {
            shoppingSteps.validarCarritoDeCompra();
        }
    }

