/**
 * <b>infrastructure</b>: where the catalogue's data comes from. Today a hard-coded value, from CJ-05 an
 * in-memory store, from CJ-13 PostgreSQL.
 *
 * <p>May depend on {@code domain} and {@code application}. Database and other technical types never leave
 * this package.
 */
package com.shopcentral.monolith.catalog.infrastructure;
