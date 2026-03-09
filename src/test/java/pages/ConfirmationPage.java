package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ConfirmationPage extends BasePage {

    // Selectores del modal SweetAlert de Demoblaze
    private By successCheckmark = By.cssSelector(".sa-success");
    private By successMessage = By.xpath("//h2[contains(text(), 'Thank you for your purchase!')]");
    private By okButton = By.xpath("//button[contains(text(), 'OK')]");

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSuccessMessageDisplayed() {
        // Esperamos a que la animación del modal termine y el texto sea visible
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
    }

    public void clickOkButton() {
        wait.until(ExpectedConditions.elementToBeClickable(okButton)).click();
    }
}