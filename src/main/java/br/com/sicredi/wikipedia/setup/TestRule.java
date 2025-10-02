package br.com.sicredi.wikipedia.setup;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Platform;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public abstract class TestRule {

    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    protected AppiumDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setup() throws MalformedURLException, URISyntaxException {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        capabilities.setPlatform(Platform.ANDROID);
        capabilities.setCapability("appium:appPackage", "org.wikipedia");
        capabilities.setCapability("appium:appActivity", "org.wikipedia.main.MainActivity");
        capabilities.setCapability("appium:autoGrantPermissions", true);
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:deviceName", "emulator-5554");
        capabilities.setCapability("appium:app", "/Users/matheus_bereta/IdeaProjects/wikipedia-mobile-sem-bs-test/src/main/resources/apps/wikipedia.apk");

        driver = new AppiumDriver(new URI(APPIUM_SERVER_URL).toURL(), capabilities);
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
