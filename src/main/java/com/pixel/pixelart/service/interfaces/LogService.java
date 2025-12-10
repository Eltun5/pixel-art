package com.pixel.pixelart.service.interfaces;

import com.pixel.pixelart.dto.response.LogResponse;
import com.pixel.pixelart.modul.User;
import com.pixel.pixelart.modul.enums.Role;

import java.util.List;
import java.util.UUID;

public interface LogService {
    void save(String message, User user);

    List<LogResponse> getAllOrderByCreatedAt(int page, int size);

    List<LogResponse> getAllByFilter(Role role, List<String> filters, int page, int size);

    LogResponse getById(UUID id);

    void update(UUID id, String message);

    void delete(UUID id);
}
