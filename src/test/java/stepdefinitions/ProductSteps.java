package stepdefinitions;

import io.cucumber.java.en.When;
import pages.ProductPage;
import hooks.Hooks;

public class ProductSteps {
    private ProductPage productPage = new ProductPage(Hooks.getDriver());

    @When("adds the product to the cart")
    public void addToCart() {
        productPage.clickAddToCart();
        productPage.acceptProductAddedAlert(); // Manejamos el alert aquí
    }
}