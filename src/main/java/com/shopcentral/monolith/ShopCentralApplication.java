package com.shopcentral.monolith;

import com.shopcentral.monolith.shared.http.HttpApi;

import java.io.IOException;

/**
 * Starts ShopCentral. This class is the composition root: the one place where objects are created and
 * wired together. Every other class receives what it needs through its constructor.
 */
public final class ShopCentralApplication {

    public static final int DEFAULT_PORT = 8080;

    private ShopCentralApplication() {
    }

    public static void main(String[] args) throws IOException {
        HttpApi api = start(DEFAULT_PORT);
        Runtime.getRuntime().addShutdownHook(new Thread(api::close, "shutdown"));
    }

    /** Wires the application and starts the server. Tests call this with port 0. */
    public static HttpApi start(int port) throws IOException {
        // TODO(lab-6.1): create a ProjectService from HardCodedProjectSettings.shopCentral().

        HttpApi api = HttpApi.create(port);
        // TODO(lab-6.2): register new ProjectRoutes(projectService) with the api, before it starts.
        api.start();
        return api;
    }
}
