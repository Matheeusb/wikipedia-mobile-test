package br.com.sicredi.wikipedia.pages;

import com.appium.arguments.Direction;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class LanguagesPage extends BasePage {

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"ADD LANGUAGE\")")
    private WebElement addLanguageButton;

    @AndroidFindBy(id = "menu_search_language")
    private WebElement searchButton;

    @AndroidFindBy(id = "languages_list_recycler")
    private WebElement languageList;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Nederlands\")]/parent::android.widget.LinearLayout")
    private WebElement nederlandsLanguage;

    public LanguagesPage(AppiumDriver driver) {
        super(driver);
    }

    public LanguagesPage addLanguage() {
        wait.until(elementToBeClickable(addLanguageButton)).click();

        return this;
    }

    public LanguagesPage selectNederlandsLanguage() {
        wait.until(visibilityOf(searchButton));

        boolean elementFound = false;

        while (!elementFound) {
            try {
                nederlandsLanguage.isDisplayed();
                elementFound = true;
                nederlandsLanguage.click();
            } catch (NoSuchElementException e) {
                actions.gesture.scroll(Direction.DOWN, 1.0, languageList);
            }
        }

        return this;
    }

    public OnboardingPage backToOnboardingPage() {
        driver.navigate().back();

        return new OnboardingPage(driver);
    }
}
