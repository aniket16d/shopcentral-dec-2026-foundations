package com.shopcentral.monolith.catalog.infrastructure;

import com.shopcentral.monolith.catalog.domain.ProjectSettings;

import java.util.List;

/**
 * The project settings, hard-coded for now. CJ-12 reads configuration from files and the environment, and
 * CJ-13 keeps the catalogue in PostgreSQL; the rest of the code does not change when that happens.
 */
public final class HardCodedProjectSettings {

    private HardCodedProjectSettings() {
    }

    public static ProjectSettings shopCentral() {
        return new ProjectSettings(
                "shopcentral",
                "ShopCentral",
                List.of("INR", "GBP", "EUR"),
                List.of("en-IN", "hi-IN", "en-GB", "de-DE"),
                List.of("IN", "GB", "DE"));
    }
}
