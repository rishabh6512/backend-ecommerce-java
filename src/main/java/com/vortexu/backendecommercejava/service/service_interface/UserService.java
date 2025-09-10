package com.vortexu.backendecommercejava.service.service_interface;

import com.vortexu.backendecommercejava.entity.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    User updateUser(User user, Long userId);

    boolean deleteUser(Long userId);

    User getUserByEmail(String email);

    User getUserById(Long userId);

    List<User> getAllUsers();

}