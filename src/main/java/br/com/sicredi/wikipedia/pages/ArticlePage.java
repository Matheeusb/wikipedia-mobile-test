package br.com.sicredi.wikipedia.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class ArticlePage extends BasePage {

    @AndroidFindBy(xpath = "//android.webkit.WebView[@text=\"Shift-left testing\"]")
    private WebElement articleContent;

    @AndroidFindBy(id = "pcs-footer-container-legal")
    private WebElement footerContainer;

    @AndroidFindBy(id = "page_save")
    private WebElement saveButton;

    public ArticlePage(AppiumDriver driver) {
        super(driver);
    }

    public HomePage saveArticle() {
        wait.until(elementToBeClickable(saveButton)).click();
        driver.navigate().back();

        if (actions.keyboard.isKeyboardShown()) {
            actions.keyboard.hideKeyboard();
        }

        driver.navigate().back();
        driver.navigate().back();

        return new HomePage(driver);
    }
}
