package br.devcadim.ecommerce_api.dto;

public record LoginResponse(
        String token,
        String tokenType,
        UserResponse user
) {}
