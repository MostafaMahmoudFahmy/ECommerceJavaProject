package com.mostafa.ecommercejavaproject.repository.cart;


import com.mostafa.ecommercejavaproject.model.Cart;
import com.mostafa.ecommercejavaproject.model.CartItem;

public interface CartDao {

    Cart getCart(Integer userId);

    void addItem(CartItem cartItem, Integer userId);
}
