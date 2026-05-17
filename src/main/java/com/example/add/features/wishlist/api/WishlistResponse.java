package com.example.add.features.wishlist.api;

import com.example.add.features.wishlist.domain.Wishlist;
import com.example.add.features.wishlist.domain.WishlistStatus;

public record WishlistResponse(
        Long wishlistId,
        long memberNo,
        String productNo,
        WishlistStatus status
) {
    public static WishlistResponse from(Wishlist wishlist) {
        return new WishlistResponse(wishlist.id(), wishlist.memberNo(), wishlist.productNo(), wishlist.status());
    }
}
