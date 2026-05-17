package com.example.add.features.wishlist.infrastructure;

import org.springframework.stereotype.Component;

@Component
public class ProductClient {

    public boolean exists(String productNo) {
        return !"INVALID".equals(productNo);
    }
}
