package com.pixel.pixelart.security.dto;

import com.pixel.pixelart.modul.enums.Role;

public record TokenResponse(
        String accessToken,
        String refreshToken,
        Role role
) {
}
