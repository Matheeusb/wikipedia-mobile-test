package br.com.sicredi.wikipedia.tests;

import br.com.sicredi.wikipedia.pages.OnboardingPage;
import br.com.sicredi.wikipedia.pages.SavedPage;
import br.com.sicredi.wikipedia.setup.TestRule;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class SaveArticleTest extends TestRule {

    @Test
    public void saveArticleTest() {
        String article = "Shift-left testing";

        SavedPage savedPage = new OnboardingPage(driver)
                .skipOnboarding()
                .goToSearchPage()
                .search(article)
                .selectFirstItemResult()
                .saveArticle()
                .goToSavedPage()
                .openSavedCard();

        assertEquals(savedPage.getFirstItemSaved().getText(), article);
    }
}
