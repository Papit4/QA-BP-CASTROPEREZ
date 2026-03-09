package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    // Botón del menú superior para ir al carrito
    private By cartMenuLink = By.id("cartur");

    // Elementos del HTML compartido
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");
    private By nameInput = By.id("name");
    private By countryInput = By.id("country");
    private By cityInput = By.id("city");
    private By cardInput = By.id("card");
    private By monthInput = By.id("month");
    private By yearInput = By.id("year");
    private By purchaseButton = By.xpath("//button[text()='Purchase']");

    // Selector para las filas de los productos en el carrito
    private By cartItemRows = By.xpath("//tbody[@id='tbodyid']/tr");

    // Método para contar cuántos productos hay
    public int getCartItemsCount() {
        // Ponemos una pequeña espera para asegurar que la tabla cargó los datos
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.presenceOfElementLocated(cartItemRows));
        return driver.findElements(cartItemRows).size();
    }

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartMenuLink)).click();
    }

    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }

    public void fillOrderModal(String name, String country, String city, String card, String month, String year) {
        // Usamos los métodos de BasePage para esperar a que sean visibles y escribir
        type(wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)), name);
        type(driver.findElement(countryInput), country);
        type(driver.findElement(cityInput), city);
        type(driver.findElement(cardInput), card);
        type(driver.findElement(monthInput), month);
        type(driver.findElement(yearInput), year);
    }

    public void clickPurchase() {
        wait.until(ExpectedConditions.elementToBeClickable(purchaseButton)).click();
    }
}