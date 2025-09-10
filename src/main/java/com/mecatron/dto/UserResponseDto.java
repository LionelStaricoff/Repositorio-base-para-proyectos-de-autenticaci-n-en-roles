package com.mecatron.dto;

import com.mecatron.entities.UserEntity;

public record UserResponseDto(
        String name,
        String imp
) {
    public UserResponseDto(UserEntity user) {
        this(user.getName(), user.getImg());
    }
}
