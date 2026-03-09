Feature: End to End E-commerce Flow in Demoblaze
  As a customer
  I want to be able to navigate the store, add products to my cart, and complete a purchase
  So that I can buy electronics securely

  # El Background se ejecuta antes de cada escenario, ahorrando líneas de código repetidas.
  Background:
    Given the user navigates to "https://www.demoblaze.com/"

  @EndToEnd @HappyPath
    Scenario: Purchase two products successfully
      # Primer producto
      When the user selects the product "Samsung galaxy s6"
      And adds the product to the cart
      And returns to the home menu
      # Segundo producto
      And the user selects the product "Nokia lumia 1520"
      And adds the product to the cart
      # Validación del carrito
      And navigates to the cart
      And the cart should contain 2 products
      # Flujo de pago
      And places the order with the following data:
        | name    | country | city | card       | month | year |
        | Enrique | Peru    | Lima | 1234567890 | 11    | 2026 |
      Then the system should display a successful purchase confirmation

  @Negative @Validation
  Scenario: Prevent purchase with empty form fields
    # Solo necesitamos un producto para probar la validación
    When the user selects the product "Samsung galaxy s6"
    And adds the product to the cart
    And navigates to the cart
    And attempts to place the order with empty data
    # Aserción de la alerta nativa de JavaScript
    Then the system should display an alert asking to fill out Name and Creditcard