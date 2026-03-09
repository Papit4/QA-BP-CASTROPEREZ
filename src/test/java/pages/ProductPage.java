package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePage {

    // El botón "Add to cart" de Demoblaze
    private By addToCartButton = By.xpath("//a[text()='Add to cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    // ¡ESTE ES EL DETALLE SENIOR PARA TUS CONCLUSIONES!
    public void acceptProductAddedAlert() {
        wait.until(ExpectedConditions.alertIsPresent()); // Esperamos que la alerta nativa aparezca
        driver.switchTo().alert().accept();              // Le damos "OK"
    }
}