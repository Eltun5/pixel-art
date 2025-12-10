package com.pixel.pixelart.security.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(@NotBlank
                           @Schema(defaultValue = "Admin Admin")
                           String userNameOrEmail,
                           @Size(min = 8)
                           @Schema(defaultValue = "Admin***")
                           String password) {
}
