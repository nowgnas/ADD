package com.example.add.features.wishlist.application;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import com.example.add.features.wishlist.domain.Wishlist;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class GetWishlistQueryServiceTest {

    @Autowired
    private AddWishlistUseCase addWishlistUseCase;

    @Autowired
    private RemoveWishlistUseCase removeWishlistUseCase;

    @Autowired
    private GetWishlistQueryService queryService;

    @Test
    void returnsOnlyActiveWishlists() {
        addWishlistUseCase.add(1001, "P0001");
        addWishlistUseCase.add(1001, "P0002");
        removeWishlistUseCase.remove(1001, "P0001");

        List<Wishlist> wishlists = queryService.getByMemberNo(1001);

        assertThat(wishlists).extracting(Wishlist::productNo).containsExactly("P0002");
    }

    @Test
    void returnsLatestModifiedFirst() throws InterruptedException {
        addWishlistUseCase.add(1001, "P0001");
        Thread.sleep(5);
        addWishlistUseCase.add(1001, "P0002");

        List<Wishlist> wishlists = queryService.getByMemberNo(1001);

        assertThat(wishlists).extracting(Wishlist::productNo).containsExactly("P0002", "P0001");
    }
}
