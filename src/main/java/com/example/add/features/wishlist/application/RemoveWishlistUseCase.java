package com.example.add.features.wishlist.application;

import com.example.add.common.time.SystemClock;
import com.example.add.features.wishlist.domain.WishlistPolicy;
import com.example.add.features.wishlist.infrastructure.WishlistRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RemoveWishlistUseCase {

    private final WishlistRepository wishlistRepository;
    private final WishlistPolicy wishlistPolicy;
    private final SystemClock systemClock;

    public RemoveWishlistUseCase(WishlistRepository wishlistRepository, WishlistPolicy wishlistPolicy, SystemClock systemClock) {
        this.wishlistRepository = wishlistRepository;
        this.wishlistPolicy = wishlistPolicy;
        this.systemClock = systemClock;
    }

    @Transactional
    public void remove(long memberNo, String productNo) {
        wishlistPolicy.validateMemberNo(memberNo);
        wishlistPolicy.validateProductNo(productNo);
        wishlistRepository.findByMemberNoAndProductNo(memberNo, productNo)
                .ifPresent(wishlist -> {
                    wishlist.delete(systemClock.now());
                    wishlistRepository.save(wishlist);
                });
    }
}
