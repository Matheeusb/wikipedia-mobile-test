package br.com.sicredi.wikipedia.pages;

import com.appium.AppiumActions;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.ui.WebDriverWait;

import static java.time.Duration.ofSeconds;
import static org.openqa.selenium.support.PageFactory.initElements;

abstract class BasePage {

    protected final AppiumDriver driver;
    protected final WebDriverWait wait;
    protected final AppiumActions actions;

    BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ofSeconds(30));
        this.actions = new AppiumActions(driver);
        initElements(new AppiumFieldDecorator(driver, ofSeconds(5)), this);
    }
}