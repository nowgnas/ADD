package com.example.add.features.wishlist.application;

import java.util.List;

import com.example.add.features.wishlist.domain.Wishlist;
import com.example.add.features.wishlist.domain.WishlistPolicy;
import com.example.add.features.wishlist.infrastructure.WishlistRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetWishlistQueryService {

    private final WishlistRepository wishlistRepository;
    private final WishlistPolicy wishlistPolicy;

    public GetWishlistQueryService(WishlistRepository wishlistRepository, WishlistPolicy wishlistPolicy) {
        this.wishlistRepository = wishlistRepository;
        this.wishlistPolicy = wishlistPolicy;
    }

    @Transactional(readOnly = true)
    public List<Wishlist> getByMemberNo(long memberNo) {
        wishlistPolicy.validateMemberNo(memberNo);
        return wishlistRepository.findActiveByMemberNo(memberNo);
    }
}
