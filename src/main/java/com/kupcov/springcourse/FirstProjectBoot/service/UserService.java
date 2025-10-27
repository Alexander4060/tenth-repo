package com.kupcov.springcourse.FirstProjectBoot.service;

import com.kupcov.springcourse.FirstProjectBoot.model.User;

import java.util.List;

public interface UserService {
    List<User> getUsers();
    User getUserById(Long id);
    void saveOrUpdateUser(User user);
    void deleteUserById(Long id);
}
