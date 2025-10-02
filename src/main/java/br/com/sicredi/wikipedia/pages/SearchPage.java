package br.com.sicredi.wikipedia.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class SearchPage extends BasePage {

    @AndroidFindBy(id = "search_src_text")
    private WebElement searchInput;

    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.ViewGroup\").instance(1)")
    private WebElement firstItemResult;

    public SearchPage(AppiumDriver driver) {
        super(driver);
    }

    public SearchPage search(String term) {
        wait.until(visibilityOf(searchInput)).sendKeys(term);
        actions.keyboard.hideKeyboard();

        return this;
    }

    public ArticlePage selectFirstItemResult() {
        wait.until(elementToBeClickable(firstItemResult)).click();

        return new ArticlePage(driver);
    }
}
