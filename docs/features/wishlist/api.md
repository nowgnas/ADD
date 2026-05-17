# Wishlist API

## Add

```http
POST /api/wishlists
Content-Type: application/json

{"memberNo":1001,"productNo":"P0001"}
```

Response:

```json
{"wishlistId":1,"memberNo":1001,"productNo":"P0001","status":"ACTIVE"}
```

## Remove

```http
DELETE /api/wishlists?memberNo=1001&productNo=P0001
```

Returns `204 No Content`.

## List

```http
GET /api/wishlists?memberNo=1001
```

Returns active wishlists in latest-first order.
