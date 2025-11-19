package com.example.orderservice.dto;

public class OrderResponseDto {

    private String message;
    private Long userId;
    private String loyaltyTier;

    public OrderResponseDto() {}

    public OrderResponseDto(String message, Long userId, String loyaltyTier) {
        this.message = message;
        this.userId = userId;
        this.loyaltyTier = loyaltyTier;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getLoyaltyTier() { return loyaltyTier; }
    public void setLoyaltyTier(String loyaltyTier) { this.loyaltyTier = loyaltyTier; }
}
