package br.devcadim.ecommerce_api.dto;

import br.devcadim.ecommerce_api.entity.User;

public record UserResponse(String email) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getEmail());
    }
}
