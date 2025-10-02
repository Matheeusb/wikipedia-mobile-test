package br.com.sicredi.wikipedia.tests;

import br.com.sicredi.wikipedia.pages.OnboardingPage;
import br.com.sicredi.wikipedia.setup.TestRule;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class LanguageTest extends TestRule {

    @Test
    public void addNederlandsLanguageTest() {
        OnboardingPage onboardingPage = new OnboardingPage(driver)
                .goToLanguagesPage()
                .addLanguage()
                .selectNederlandsLanguage()
                .backToOnboardingPage();

        assertTrue(onboardingPage.getSecondLanguageLabel().getText().contains("Nederlands"));
    }
}
