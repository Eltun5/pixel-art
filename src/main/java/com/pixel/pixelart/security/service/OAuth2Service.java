package com.pixel.pixelart.security.service;

import com.pixel.pixelart.modul.User;
import com.pixel.pixelart.security.dto.TokenResponse;
import com.pixel.pixelart.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OAuth2Service {
    private static final String HEADER = "oauth2_uuid_";

    private final RedisService redisService;

    private final JwtService jwtService;

    private final UserService userService;

    public TokenResponse getToken(String id) {
        String email = redisService.getContent(HEADER, id);
        redisService.deleteContent(HEADER, id);

        User user = userService.getByEmail(email);

        String userName = user.getUsername();

        String accessToken = jwtService.generateAccessToken(userName);
        String refreshToken = jwtService.generateRefreshToken(userName);

        return new TokenResponse(accessToken, refreshToken, user.getRole());
    }
}
