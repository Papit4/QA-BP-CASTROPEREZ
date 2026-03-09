package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import hooks.Hooks;
import pages.ConfirmationPage;

import java.util.List;
import java.util.Map;

public class CartSteps {
    private CartPage cartPage = new CartPage(Hooks.getDriver());
    private ConfirmationPage confirmationPage = new ConfirmationPage(Hooks.getDriver());


    @Then("the system should display a successful purchase confirmation")
    public void verifyPurchaseSuccess() {
        org.junit.Assert.assertTrue(
                "El mensaje de compra exitosa no se mostró",
                confirmationPage.isSuccessMessageDisplayed()
        );

        // 2. Cerramos el modal limpiamente
        confirmationPage.clickOkButton();
    }

    @When("navigates to the cart")
    public void goToCart() {
        cartPage.navigateToCart();
    }

    @When("places the order with the following data:")
    public void placeOrder(DataTable dataTable) {
        cartPage.clickPlaceOrder();

        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);
        Map<String, String> row = data.get(0);

        cartPage.fillOrderModal(
                row.get("name"), row.get("country"), row.get("city"),
                row.get("card"), row.get("month"), row.get("year")
        );

        cartPage.clickPurchase();
    }

    @When("attempts to place the order with empty data")
    public void attempts_to_place_the_order_with_empty_data() {
        cartPage.clickPlaceOrder();

        cartPage.clickPurchase();
    }

    @Then("the cart should contain {int} products")
    public void verifyCartContainsProducts(int expectedCount) {
        int actualCount = cartPage.getCartItemsCount();
        org.junit.Assert.assertEquals("La cantidad de productos en el carrito no es la esperada.", expectedCount, actualCount);
    }


    @Then("the system should display an alert asking to fill out Name and Creditcard")
    public void the_system_should_display_an_alert_asking_to_fill_out_name_and_creditcard() {
        org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(Hooks.getDriver(), java.time.Duration.ofSeconds(10));
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent());

        String alertText = Hooks.getDriver().switchTo().alert().getText();

        org.junit.Assert.assertEquals("El mensaje de la alerta no es el esperado", "Please fill out Name and Creditcard.", alertText);

        Hooks.getDriver().switchTo().alert().accept();
    }
}