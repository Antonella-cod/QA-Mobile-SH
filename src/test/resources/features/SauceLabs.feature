
@LoginTest
Feature: Compras en la Aplicacion SauceLabs
  Como usuario de la tienda en linea
  Quiero agregar productos al carrito de compras
  Para validar que la funcionalidad del carrito funciona correctamente

  @Login1
  Scenario Outline: Agregar productos al carrito y validar
    Given estoy en la aplicacion de SauceLabs
    And valido que carguen correctamente los productos en la galeria
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente

    Examples:
      | PRODUCTO                   | UNIDADES |
      | Sauce Labs Backpack        | 1        |
     | Sauce Labs Bolt - T-Shirt  | 1        |
      | Sauce Labs Bike Light      | 2        |
