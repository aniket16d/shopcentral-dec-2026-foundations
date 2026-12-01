package com.shopcentral.monolith.catalog.api;

import java.util.List;

/**
 * The JSON body of {@code GET /api/project}, field for field the shape the storefront reads. It is kept apart
 * from {@link com.shopcentral.monolith.catalog.domain.ProjectSettings} so the wire contract and the domain can
 * change independently.
 */
public record ProjectView(String key, String name, List<String> currencies, List<String> languages,
                          List<String> countries) {
}
