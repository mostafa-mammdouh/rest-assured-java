package api.base;

import api.clients.CatalogClient;
import core.fixtures.CatalogServer;
import java.io.IOException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class ApiTestBase {
    private CatalogServer server;
    protected CatalogClient catalog;

    @BeforeClass
    public void startCatalog() throws IOException {
        server = new CatalogServer();
        catalog = new CatalogClient(server.baseUrl());
    }

    @AfterClass(alwaysRun = true)
    public void stopCatalog() {
        if (server != null) {
            server.close();
        }
    }
}
