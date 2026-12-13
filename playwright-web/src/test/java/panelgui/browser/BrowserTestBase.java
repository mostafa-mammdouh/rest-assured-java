package panelgui.browser;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import core.fixtures.CatalogServer;
import java.io.IOException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BrowserTestBase {
    private CatalogServer server;
    private Playwright playwright;
    protected Browser browser;
    protected String baseUrl;

    @BeforeClass
    public void startBrowser() throws IOException {
        server = new CatalogServer();
        baseUrl = server.baseUrl();
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome"));
    }

    @AfterClass(alwaysRun = true)
    public void stopBrowser() {
        try {
            if (playwright != null) {
                playwright.close();
            }
        } finally {
            if (server != null) {
                server.close();
            }
        }
    }
}
