package com.example.add.features.wishlist.infrastructure;

import java.util.List;
import java.util.Optional;

import com.example.add.features.wishlist.domain.WishlistStatus;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistJpaRepository extends JpaRepository<WishlistEntity, Long> {

    Optional<WishlistEntity> findByMemberNoAndProductNo(long memberNo, String productNo);

    List<WishlistEntity> findAllByMemberNoAndStatusOrderByModifiedAtDesc(long memberNo, WishlistStatus status);
}
