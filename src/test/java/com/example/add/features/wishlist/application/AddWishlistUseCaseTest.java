package com.example.add.features.wishlist.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.add.features.wishlist.domain.Wishlist;
import com.example.add.features.wishlist.domain.WishlistStatus;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class AddWishlistUseCaseTest {

    @Autowired
    private AddWishlistUseCase addWishlistUseCase;

    @Autowired
    private RemoveWishlistUseCase removeWishlistUseCase;

    @Test
    void addsWishlist() {
        Wishlist wishlist = addWishlistUseCase.add(1001, "P0001");

        assertThat(wishlist.id()).isNotNull();
        assertThat(wishlist.memberNo()).isEqualTo(1001);
        assertThat(wishlist.productNo()).isEqualTo("P0001");
        assertThat(wishlist.status()).isEqualTo(WishlistStatus.ACTIVE);
    }

    @Test
    void returnsExistingWishlistWhenDuplicated() {
        Wishlist first = addWishlistUseCase.add(1001, "P0001");
        Wishlist second = addWishlistUseCase.add(1001, "P0001");

        assertThat(second.id()).isEqualTo(first.id());
        assertThat(second.status()).isEqualTo(WishlistStatus.ACTIVE);
    }

    @Test
    void restoresDeletedWishlist() {
        Wishlist created = addWishlistUseCase.add(1001, "P0001");
        removeWishlistUseCase.remove(1001, "P0001");

        Wishlist restored = addWishlistUseCase.add(1001, "P0001");

        assertThat(restored.id()).isEqualTo(created.id());
        assertThat(restored.status()).isEqualTo(WishlistStatus.ACTIVE);
    }

    @Test
    void rejectsUnknownProduct() {
        assertThatThrownBy(() -> addWishlistUseCase.add(1001, "INVALID"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("product does not exist");
    }
}
