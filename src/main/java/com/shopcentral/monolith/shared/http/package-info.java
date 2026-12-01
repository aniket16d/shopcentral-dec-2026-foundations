/**
 * The pre-built HTTP layer: a small router on the JDK's {@code com.sun.net.httpserver}, JSON with Jackson, and
 * errors as RFC 9457 problem details.
 *
 * <p>It is here so ShopCentral can answer the storefront from the first session. You do not need to read it
 * yet. Each feature's {@code api} package registers its routes with {@link com.shopcentral.monolith.shared.http.HttpApi};
 * nothing in {@code domain} or {@code application} may import this package. CJ-16 replaces it with an HTTP
 * layer you write yourself, using annotations and reflection.
 */
package com.shopcentral.monolith.shared.http;
