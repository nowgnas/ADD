package com.example.add.features.wishlist.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class WishlistPolicyTest {

    private final WishlistPolicy policy = new WishlistPolicy();

    @Test
    void memberNoMustBePositive() {
        assertThatThrownBy(() -> policy.validateMemberNo(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("memberNo");
    }

    @Test
    void productNoMustNotBeBlank() {
        assertThatThrownBy(() -> policy.validateProductNo(" "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("productNo");
    }

    @Test
    void productMustExist() {
        assertThatThrownBy(() -> policy.validateProductExists("INVALID", false))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("product does not exist");
    }
}
