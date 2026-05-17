package com.example.add.features.wishlist.domain;

import java.time.Instant;

public class Wishlist {

    private final Long id;
    private final long memberNo;
    private final String productNo;
    private WishlistStatus status;
    private final Instant createdAt;
    private Instant modifiedAt;

    private Wishlist(Long id, long memberNo, String productNo, WishlistStatus status, Instant createdAt, Instant modifiedAt) {
        this.id = id;
        this.memberNo = memberNo;
        this.productNo = productNo;
        this.status = status;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }

    public static Wishlist create(long memberNo, String productNo, Instant now) {
        return new Wishlist(null, memberNo, productNo, WishlistStatus.ACTIVE, now, now);
    }

    public static Wishlist restore(Long id, long memberNo, String productNo, WishlistStatus status, Instant createdAt, Instant modifiedAt) {
        return new Wishlist(id, memberNo, productNo, status, createdAt, modifiedAt);
    }

    public void delete(Instant now) {
        this.status = WishlistStatus.DELETED;
        this.modifiedAt = now;
    }

    public boolean isActive() {
        return status == WishlistStatus.ACTIVE;
    }

    public void restoreIfDeleted(Instant now) {
        if (status == WishlistStatus.DELETED) {
            this.status = WishlistStatus.ACTIVE;
            this.modifiedAt = now;
        }
    }

    public Long id() {
        return id;
    }

    public long memberNo() {
        return memberNo;
    }

    public String productNo() {
        return productNo;
    }

    public WishlistStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant modifiedAt() {
        return modifiedAt;
    }
}
