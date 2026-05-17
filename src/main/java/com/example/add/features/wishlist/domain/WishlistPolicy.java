package com.example.add.features.wishlist.domain;

import org.springframework.stereotype.Component;

@Component
public class WishlistPolicy {

    public void validateMemberNo(long memberNo) {
        if (memberNo <= 0) {
            throw new IllegalArgumentException("memberNo must be positive");
        }
    }

    public void validateProductNo(String productNo) {
        if (productNo == null || productNo.isBlank()) {
            throw new IllegalArgumentException("productNo must not be blank");
        }
    }

    public void validateProductExists(String productNo, boolean exists) {
        validateProductNo(productNo);
        if (!exists) {
            throw new IllegalArgumentException("product does not exist: " + productNo);
        }
    }
}
