package com.example.add.features.wishlist.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record WishlistRequest(
        @Positive long memberNo,
        @NotBlank String productNo
) {
}
