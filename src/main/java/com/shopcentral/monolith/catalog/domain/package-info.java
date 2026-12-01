// TODO(lab-3.1): read this file and the package-info.java of application, infrastructure and api. Each one
//  states what its role may depend on. LayeringTest enforces exactly these rules.
/**
 * <b>domain</b>: what the catalogue is. Value objects, entities and the rules that keep them valid.
 *
 * <p>Depends on nothing outside the domain: no HTTP, no JSON, no database, no {@code api},
 * {@code application} or {@code infrastructure}. It is the code that survives every later stage unchanged.
 */
package com.shopcentral.monolith.catalog.domain;
