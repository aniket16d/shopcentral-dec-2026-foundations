/**
 * <b>api</b>: how the catalogue is reached over HTTP. Routes, the JSON views the storefront reads, and the
 * mappers from domain to view.
 *
 * <p>May depend on {@code application}, {@code domain} and the HTTP layer. Nothing depends on {@code api}
 * except the composition root.
 */
package com.shopcentral.monolith.catalog.api;
