package com.example.add.features.wishlist.api;

import java.util.List;

import com.example.add.features.wishlist.application.AddWishlistUseCase;
import com.example.add.features.wishlist.application.GetWishlistQueryService;
import com.example.add.features.wishlist.application.RemoveWishlistUseCase;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/wishlists")
public class WishlistController {

    private final AddWishlistUseCase addWishlistUseCase;
    private final RemoveWishlistUseCase removeWishlistUseCase;
    private final GetWishlistQueryService getWishlistQueryService;

    public WishlistController(
            AddWishlistUseCase addWishlistUseCase,
            RemoveWishlistUseCase removeWishlistUseCase,
            GetWishlistQueryService getWishlistQueryService
    ) {
        this.addWishlistUseCase = addWishlistUseCase;
        this.removeWishlistUseCase = removeWishlistUseCase;
        this.getWishlistQueryService = getWishlistQueryService;
    }

    @PostMapping
    public WishlistResponse add(@Valid @RequestBody WishlistRequest request) {
        return WishlistResponse.from(addWishlistUseCase.add(request.memberNo(), request.productNo()));
    }

    @DeleteMapping
    public ResponseEntity<Void> remove(@RequestParam @Positive long memberNo, @RequestParam String productNo) {
        removeWishlistUseCase.remove(memberNo, productNo);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<WishlistResponse> get(@RequestParam @Positive long memberNo) {
        return getWishlistQueryService.getByMemberNo(memberNo)
                .stream()
                .map(WishlistResponse::from)
                .toList();
    }
}
