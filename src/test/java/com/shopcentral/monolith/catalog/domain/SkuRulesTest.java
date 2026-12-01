package com.shopcentral.monolith.catalog.domain;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

/** Lab 5: the SKU rules as a specification, one row per case. You write this class. */
@Disabled("enable in Lab 5")
@DisplayName("A SKU")
class SkuRulesTest {

    @Test
    @DisplayName("is the same SKU however the shopper typed it")
    void isNormalisedOnTheWayIn() {
        // TODO(lab-5.1): write this test in three blocks.
        // given a SKU typed in lower case with spaces around it

        // when it is made

        // then it is stored trimmed and in upper case
    }

    // TODO(lab-5.2): a @ParameterizedTest with @CsvSource: typed value, then the value you expect it to become.

    // TODO(lab-5.3): a @ParameterizedTest with @ValueSource(strings = {...}): every input that must be rejected.

    // TODO(lab-5.4): one @Test for the boundary: exactly MAX_LENGTH characters is accepted, one more is not.
}
