package panelgui.tests;

import com.microsoft.playwright.BrowserContext;
import org.testng.annotations.Test;
import panelgui.browser.BrowserTestBase;
import panelgui.pages.CatalogPage;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class CatalogPageTests extends BrowserTestBase {
    @Test
    public void showsBooksWhenBrowsingTheCatalog() {
        try (BrowserContext context = browser.newContext()) {
            CatalogPage catalog = new CatalogPage(context.newPage());
            catalog.open(baseUrl);

            catalog.browseBooks();

            assertThat(catalog.books()).hasText(new String[] {"Moonlight Atlas", "River of Paper"});
        }
    }
}
