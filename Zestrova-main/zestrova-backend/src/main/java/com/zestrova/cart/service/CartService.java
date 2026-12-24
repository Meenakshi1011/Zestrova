package com.zestrova.cart.service;

import com.zestrova.cart.dto.AddToCartRequest;
import com.zestrova.cart.dto.CartResponse;
import com.zestrova.cart.dto.UpdateCartItemRequest;

import java.util.UUID;

public interface CartService {

    CartResponse getMyCart();

    CartResponse addToCart(AddToCartRequest request);

    CartResponse updateCartItem(
            UUID cartItemId,
            UpdateCartItemRequest request
    );

    void removeCartItem(UUID cartItemId);

    void clearCart();
}