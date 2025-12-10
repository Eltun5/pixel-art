package com.pixel.pixelart.security.service.interfaces;

import com.pixel.pixelart.security.dto.LoginRequest;
import com.pixel.pixelart.security.dto.RegisterRequest;
import com.pixel.pixelart.security.dto.ResetPasswordRequest;
import com.pixel.pixelart.security.dto.TokenResponse;

public interface AuthService {
    String register(RegisterRequest request);

    TokenResponse login(LoginRequest request);

    void logout(String username);

    TokenResponse refresh(String refreshToken);

    void forgetPassword(String email);

    String verifyEmailCode(String email, String  code);

    String resetPassword(ResetPasswordRequest request);

    TokenResponse resetCurrentUserPassword(String oldPassword, String newPassword);
}