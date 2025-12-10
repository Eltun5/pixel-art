package com.pixel.pixelart.service.impl;

import com.pixel.pixelart.exception.NotFoundException;
import com.pixel.pixelart.exception.UserNotLoginException;
import com.pixel.pixelart.modul.User;
import com.pixel.pixelart.modul.enums.Role;
import com.pixel.pixelart.repository.UserRepository;
import com.pixel.pixelart.security.modul.CustomUserDetails;
import com.pixel.pixelart.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User save(User user) {
        log.info("User saving.");
        User save = userRepository.save(user);
        log.info("User saved.");
        return save;
    }

    @Override
    public User getByUserName(String userName) {
        return userRepository.findByUsername(userName).orElseThrow(() ->
                new NotFoundException("User not found : " + userName));
    }

    @Override
    public User getByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() ->
                new NotFoundException("User not found : " + email));
    }

    @Override
    public User getByUsernameOrEmail(String usernameOrEmail) {
        return userRepository.findByUsernameOrEmail(usernameOrEmail, usernameOrEmail).orElseThrow(() ->
                new NotFoundException("User not found : " + usernameOrEmail));
    }

    @Override
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || "anonymousUser".equals(authentication.getPrincipal()))
            throw new UserNotLoginException("İstifadəçi tapılmadı");

        CustomUserDetails principal = (CustomUserDetails) authentication.getPrincipal();

        return getByUserName(principal.getUsername());
    }

    @Override
    public User getCurrentUserOrNull() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || "anonymousUser".equals(authentication.getPrincipal()))
            return null;

        CustomUserDetails principal = (CustomUserDetails) authentication.getPrincipal();

        return getByUserName(principal.getUsername());
    }

    @Override
    public boolean existsByRole(Role role) {
        return userRepository.existsByRole(role);
    }

    @Override
    public boolean existsByUserName(String userName) {
        return userRepository.existsByUsername(userName);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
