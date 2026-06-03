package com.re.ss10.service;

import com.re.ss10.dto.CartItemRequest;
import com.re.ss10.dto.CartItemResponse;
import com.re.ss10.entity.CartItem;
import com.re.ss10.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CartItemService {
    private final CartItemRepository cartItemRepository;

    public List<CartItemResponse>  getCartItems() {
        List<CartItem> cartItems = cartItemRepository.findAll();
        List<CartItemResponse> cartItemResponseList = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            cartItemResponseList.add(new CartItemResponse(cartItem.getUserId(), cartItem.getProductId(), cartItem.getQuantity()));
        }
        return cartItemResponseList;
    }

    public CartItemResponse postCartItem (CartItemRequest request){
        CartItem cartItem = new CartItem();
        cartItem.setUserId(request.getUserId());
        cartItem.setProductId(request.getProductId());
        cartItem.setQuantity(request.getQuantity());

        cartItemRepository.save(cartItem);
        return new CartItemResponse(request.getUserId(), request.getProductId(), request.getQuantity());
    }
}
