package com.example.add.features.wishlist.infrastructure;

import java.time.Instant;

import com.example.add.features.wishlist.domain.Wishlist;
import com.example.add.features.wishlist.domain.WishlistStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
        name = "wishlists",
        uniqueConstraints = @UniqueConstraint(name = "uk_wishlists_member_product", columnNames = {"member_no", "product_no"})
)
public class WishlistEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_no", nullable = false)
    private long memberNo;

    @Column(name = "product_no", nullable = false, length = 64)
    private String productNo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private WishlistStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "modified_at", nullable = false)
    private Instant modifiedAt;

    protected WishlistEntity() {
    }

    private WishlistEntity(Long id, long memberNo, String productNo, WishlistStatus status, Instant createdAt, Instant modifiedAt) {
        this.id = id;
        this.memberNo = memberNo;
        this.productNo = productNo;
        this.status = status;
        this.createdAt = createdAt;
        this.modifiedAt = modifiedAt;
    }

    public static WishlistEntity from(Wishlist wishlist) {
        return new WishlistEntity(
                wishlist.id(),
                wishlist.memberNo(),
                wishlist.productNo(),
                wishlist.status(),
                wishlist.createdAt(),
                wishlist.modifiedAt()
        );
    }

    public void updateFrom(Wishlist wishlist) {
        this.status = wishlist.status();
        this.modifiedAt = wishlist.modifiedAt();
    }

    public Wishlist toDomain() {
        return Wishlist.restore(id, memberNo, productNo, status, createdAt, modifiedAt);
    }
}
