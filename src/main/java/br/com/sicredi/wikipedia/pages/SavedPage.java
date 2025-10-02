package br.com.sicredi.wikipedia.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import lombok.Getter;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

@Getter
public class SavedPage extends BasePage {

    @AndroidFindBy(id = "item_title")
    private WebElement savedCard;

    @AndroidFindBy(id = "page_list_item_title")
    private WebElement firstItemSaved;

    public SavedPage(AppiumDriver driver) {
        super(driver);
    }

    public SavedPage openSavedCard() {
        wait.until(elementToBeClickable(savedCard)).click();

        return this;
    }
}
