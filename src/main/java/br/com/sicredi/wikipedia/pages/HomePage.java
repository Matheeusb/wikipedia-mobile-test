package br.com.sicredi.wikipedia.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class HomePage extends BasePage {

    @AndroidFindBy(accessibility = "Search Wikipedia")
    private WebElement searchButton;

    @AndroidFindBy(accessibility = "Saved")
    private WebElement savedButton;

    public HomePage(AppiumDriver driver) {
        super(driver);
    }

    public SearchPage goToSearchPage() {
        wait.until(elementToBeClickable(searchButton)).click();

        return new SearchPage(driver);
    }

    public SavedPage goToSavedPage() {
        wait.until(elementToBeClickable(savedButton)).click();

        return new SavedPage(driver);
    }
}
