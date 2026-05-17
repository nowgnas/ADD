package com.example.add.features.wishlist.infrastructure;

import java.util.List;
import java.util.Optional;

import com.example.add.features.wishlist.domain.Wishlist;
import com.example.add.features.wishlist.domain.WishlistStatus;

import org.springframework.stereotype.Repository;

@Repository
public class WishlistRepository {

    private final WishlistJpaRepository jpaRepository;

    public WishlistRepository(WishlistJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    public Wishlist save(Wishlist wishlist) {
        WishlistEntity entity = wishlist.id() == null
                ? WishlistEntity.from(wishlist)
                : jpaRepository.findById(wishlist.id()).orElseGet(() -> WishlistEntity.from(wishlist));
        entity.updateFrom(wishlist);
        return jpaRepository.save(entity).toDomain();
    }

    public Optional<Wishlist> findByMemberNoAndProductNo(long memberNo, String productNo) {
        return jpaRepository.findByMemberNoAndProductNo(memberNo, productNo)
                .map(WishlistEntity::toDomain);
    }

    public List<Wishlist> findActiveByMemberNo(long memberNo) {
        return jpaRepository.findAllByMemberNoAndStatusOrderByModifiedAtDesc(memberNo, WishlistStatus.ACTIVE)
                .stream()
                .map(WishlistEntity::toDomain)
                .toList();
    }
}
