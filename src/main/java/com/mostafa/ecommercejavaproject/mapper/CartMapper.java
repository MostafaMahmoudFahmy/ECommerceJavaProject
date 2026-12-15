package com.mostafa.ecommercejavaproject.mapper;

import com.mostafa.ecommercejavaproject.dto.cart.CartItemResponse;
import com.mostafa.ecommercejavaproject.dto.cart.CartResponse;
import com.mostafa.ecommercejavaproject.dto.user.UserResponse;
import com.mostafa.ecommercejavaproject.mapper.product.ProductMapper;
import com.mostafa.ecommercejavaproject.model.Cart;
import com.mostafa.ecommercejavaproject.model.CartItem;
import com.mostafa.ecommercejavaproject.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;



@Mapper(componentModel = "spring", uses = ProductMapper.class)
public interface CartMapper {

    // the total price is calculated by CartService
    @Mapping(target = "totalPrice", ignore = true)
    CartResponse toCartResponse(Cart cart);

    CartItemResponse toCartItemResponse(CartItem cartItem);

    UserResponse toUserResponse(User user);
}
