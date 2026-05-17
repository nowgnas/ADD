# Wishlist Feature

The wishlist feature lets a member add, remove, and list wished products.

## API

- `POST /api/wishlists`
- `DELETE /api/wishlists?memberNo={memberNo}&productNo={productNo}`
- `GET /api/wishlists?memberNo={memberNo}`

## Package

`com.example.add.features.wishlist`

## Rules

- A member cannot create duplicate active wishlist rows for the same product.
- Duplicate add requests return the existing wishlist.
- Deleted wishlist rows are restored when added again.
- Remove uses soft delete.
- Queries return only `ACTIVE` rows ordered by latest modification time.
