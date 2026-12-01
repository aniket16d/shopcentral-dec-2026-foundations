package com.shopcentral.monolith.shared.http;

/** A feature's routes. Each feature's {@code api} package has one implementation. */
@FunctionalInterface
public interface Routes {

    void register(HttpApi api);
}
