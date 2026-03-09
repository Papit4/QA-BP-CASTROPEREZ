package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    // Selector estático para el menú "Home" para regresar después de agregar un producto
    private By homeMenu = By.xpath("//li[contains(@class, 'nav-item')]/a[contains(text(), 'Home')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Método dinámico: Encuentra el enlace basándose en el texto que le pasemos desde Cucumber
    public void selectProduct(String productName) {
        By productLocator = By.xpath("//a[text()='" + productName + "']");
        // Demoblaze es asíncrono, siempre esperamos a que sea clicable
        wait.until(ExpectedConditions.elementToBeClickable(productLocator)).click();
    }

    public void returnToHome() {
        wait.until(ExpectedConditions.elementToBeClickable(homeMenu)).click();
    }
}