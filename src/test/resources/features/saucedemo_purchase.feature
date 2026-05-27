Feature: Flujo de compra en SauceDemo

  @e2e @purchase
  Scenario: Comprar dos productos exitosamente
    Given el usuario abre SauceDemo
    When inicia sesion con credenciales validas
    And agrega los productos "Sauce Labs Backpack" y "Sauce Labs Bike Light" al carrito
    And visualiza el carrito de compras
    And completa el checkout con nombre "Anderson", apellido "Luque" y codigo postal "1010"
    And finaliza la compra
    Then debe ver la confirmacion "Thank you for your order!"
