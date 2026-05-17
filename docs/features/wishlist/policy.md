# Wishlist Policy

- `memberNo` must be positive.
- `productNo` must not be blank.
- Product existence is checked through `ProductClient`.
- `ProductClient` treats `INVALID` as a missing product and all other product numbers as existing.
- Delete is idempotent for missing wishlist rows.
