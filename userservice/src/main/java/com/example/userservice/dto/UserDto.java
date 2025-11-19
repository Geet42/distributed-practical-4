package com.example.userservice.dto;

public class UserDto {

    private Long id;
    private String name;
    private String email;
    private String loyaltyTier;

    public UserDto() {}

    public UserDto(Long id, String name, String email, String loyaltyTier) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.loyaltyTier = loyaltyTier;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLoyaltyTier() {
        return loyaltyTier;
    }

    public void setLoyaltyTier(String loyaltyTier) {
        this.loyaltyTier = loyaltyTier;
    }
}
