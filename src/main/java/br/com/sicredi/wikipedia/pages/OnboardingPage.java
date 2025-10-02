package br.com.sicredi.wikipedia.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import lombok.Getter;
import org.openqa.selenium.WebElement;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

@Getter
public class OnboardingPage extends BasePage {

    @AndroidFindBy(id = "fragment_onboarding_skip_button")
    private WebElement skipButton;

    @AndroidFindBy(id = "addLangContainer")
    private WebElement addLanguageButton;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"2.\t\tNederlands\")")
    private WebElement secondLanguageLabel;

    public OnboardingPage(AppiumDriver driver) {
        super(driver);
    }

    public HomePage skipOnboarding() {
        wait.until(elementToBeClickable(skipButton)).click();

        return new HomePage(driver);
    }

    public LanguagesPage goToLanguagesPage() {
        wait.until(elementToBeClickable(addLanguageButton)).click();

        return new LanguagesPage(driver);
    }
}
