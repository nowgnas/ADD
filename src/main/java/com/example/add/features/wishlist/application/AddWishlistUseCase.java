package com.example.add.features.wishlist.application;

import com.example.add.common.time.SystemClock;
import com.example.add.features.wishlist.domain.Wishlist;
import com.example.add.features.wishlist.domain.WishlistPolicy;
import com.example.add.features.wishlist.infrastructure.ProductClient;
import com.example.add.features.wishlist.infrastructure.WishlistRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AddWishlistUseCase {

    private final WishlistRepository wishlistRepository;
    private final ProductClient productClient;
    private final WishlistPolicy wishlistPolicy;
    private final SystemClock systemClock;

    public AddWishlistUseCase(
            WishlistRepository wishlistRepository,
            ProductClient productClient,
            WishlistPolicy wishlistPolicy,
            SystemClock systemClock
    ) {
        this.wishlistRepository = wishlistRepository;
        this.productClient = productClient;
        this.wishlistPolicy = wishlistPolicy;
        this.systemClock = systemClock;
    }

    @Transactional
    public Wishlist add(long memberNo, String productNo) {
        wishlistPolicy.validateMemberNo(memberNo);
        wishlistPolicy.validateProductExists(productNo, productClient.exists(productNo));

        return wishlistRepository.findByMemberNoAndProductNo(memberNo, productNo)
                .map(existing -> {
                    existing.restoreIfDeleted(systemClock.now());
                    return wishlistRepository.save(existing);
                })
                .orElseGet(() -> wishlistRepository.save(Wishlist.create(memberNo, productNo, systemClock.now())));
    }
}
