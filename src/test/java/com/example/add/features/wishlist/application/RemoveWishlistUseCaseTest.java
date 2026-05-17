package com.example.add.features.wishlist.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.add.features.wishlist.domain.WishlistStatus;
import com.example.add.features.wishlist.infrastructure.WishlistRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class RemoveWishlistUseCaseTest {

    @Autowired
    private AddWishlistUseCase addWishlistUseCase;

    @Autowired
    private RemoveWishlistUseCase removeWishlistUseCase;

    @Autowired
    private WishlistRepository wishlistRepository;

    @Test
    void marksExistingWishlistAsDeleted() {
        addWishlistUseCase.add(1001, "P0001");

        removeWishlistUseCase.remove(1001, "P0001");

        assertThat(wishlistRepository.findByMemberNoAndProductNo(1001, "P0001"))
                .hasValueSatisfying(wishlist -> assertThat(wishlist.status()).isEqualTo(WishlistStatus.DELETED));
    }

    @Test
    void removingMissingWishlistSucceeds() {
        removeWishlistUseCase.remove(1001, "P0001");

        assertThat(wishlistRepository.findByMemberNoAndProductNo(1001, "P0001")).isEmpty();
    }
}
