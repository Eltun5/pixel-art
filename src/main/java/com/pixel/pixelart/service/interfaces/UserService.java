package com.pixel.pixelart.service.interfaces;

import com.pixel.pixelart.modul.User;
import com.pixel.pixelart.modul.enums.Role;

public interface UserService {
    User save(User user);

    User getByUserName(String userName);

    User getByEmail(String email);

    User getByUsernameOrEmail(String usernameOrEmail);

    User getCurrentUser();

    User getCurrentUserOrNull();

    boolean existsByRole(Role role);

    boolean existsByUserName(String userName);

    boolean existsByEmail(String email);
}
