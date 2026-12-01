package com.shopcentral.monolith.catalog.domain;

import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * A stock-keeping unit: the code that identifies one sellable variant, such as {@code TSHIRT-BLK-M} or
 * {@code RICE-BASMATI-5KG}.
 *
 * <p>A value object. A {@code Sku} that exists is valid: trimmed, upper case, 3 to 40 characters of letters and
 * digits in groups joined by single hyphens. Bad input is rejected when the object is made, so no other class
 * ever checks a SKU again.
 */
public final class Sku {

    public static final int MIN_LENGTH = 3;
    public static final int MAX_LENGTH = 40;
    private static final Pattern FORMAT = Pattern.compile("[A-Z0-9]+(-[A-Z0-9]+)*");

    private final String value;

    private Sku(String value) {
        this.value = value;
    }

    /** Normalises, then validates. Throws {@link IllegalArgumentException} with the reason when the input is bad. */
    public static Sku of(String raw) {
        // TODO(lab-4.1): refuse null with Objects.requireNonNull(raw, "sku"), then strip and upper-case
        //  with Locale.ROOT.
        // TODO(lab-4.2): refuse a blank SKU, then one shorter than MIN_LENGTH or longer than MAX_LENGTH.
        // TODO(lab-4.3): refuse anything FORMAT does not match, then return new Sku(normalised).
        throw new UnsupportedOperationException("TODO(lab-4.1)");
    }

    public String value() {
        return value;
    }

    // TODO(lab-4.4): override toString() to return the value, so a Sku reads well in logs and test failures.
}
