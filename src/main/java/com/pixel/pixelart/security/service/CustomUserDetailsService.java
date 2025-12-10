package com.pixel.pixelart.security.service;

import com.pixel.pixelart.modul.User;
import com.pixel.pixelart.security.modul.CustomUserDetails;
import com.pixel.pixelart.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserService userService;

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        return getCustomUserDetails(userService.getByUserName(userName));
    }

    public CustomUserDetails getCustomUserDetails(User user) {
        return new CustomUserDetails(user);
    }
}
