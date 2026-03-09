package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.HomePage;
import hooks.Hooks;

public class HomeSteps {
    private HomePage homePage = new HomePage(Hooks.getDriver());

    @Given("the user navigates to {string}")
    public void navigateTo(String url) {
        Hooks.getDriver().get(url);
    }

    @When("the user selects the product {string}")
    public void selectProduct(String productName) {
        homePage.selectProduct(productName);
    }

    @When("returns to the home menu")
    public void returnHome() {
        homePage.returnToHome();
    }
}