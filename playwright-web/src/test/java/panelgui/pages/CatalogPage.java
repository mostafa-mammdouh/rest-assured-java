package panelgui.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public final class CatalogPage {
    private final Page page;

    public CatalogPage(Page page) {
        this.page = page;
    }

    public void open(String baseUrl) {
        page.navigate(baseUrl + "/catalog");
    }

    public void browseBooks() {
        page.getByTestId("browse-books").click();
    }

    public Locator books() {
        return page.getByTestId("book-list").locator("li");
    }
}
