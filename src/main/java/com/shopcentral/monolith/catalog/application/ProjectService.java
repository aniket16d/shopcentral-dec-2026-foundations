package com.shopcentral.monolith.catalog.application;

import com.shopcentral.monolith.catalog.domain.ProjectSettings;

import java.util.Objects;

/** The project-settings use case. It does not know where the settings come from; the composition root does. */
public final class ProjectService {

    private final ProjectSettings settings;

    public ProjectService(ProjectSettings settings) {
        this.settings = Objects.requireNonNull(settings, "settings");
    }

    public ProjectSettings current() {
        return settings;
    }
}
