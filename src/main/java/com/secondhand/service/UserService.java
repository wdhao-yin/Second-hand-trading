package com.secondhand.service;

import com.secondhand.entity.User;

public interface UserService {
    
    User register(User user);
    
    User login(String username, String password);
    
    User getUserById(Long id);
    
    User updateUser(User user);
    
    void deleteUser(Long id);
}
