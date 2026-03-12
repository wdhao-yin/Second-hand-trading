package com.secondhand.service.impl;

import com.secondhand.entity.User;
import com.secondhand.exception.BusinessException;
import com.secondhand.repository.UserRepository;
import com.secondhand.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new BusinessException("用户名已存在");
        }
        if (user.getPhone() != null && userRepository.existsByPhone(user.getPhone())) {
            throw new BusinessException("手机号已存在");
        }
        if (user.getEmail() != null && userRepository.existsByEmail(user.getEmail())) {
            throw new BusinessException("邮箱已存在");
        }
        user.setStatus("ACTIVE");
        return userRepository.save(user);
    }

    @Override
    public User login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new BusinessException("用户名或密码错误"));
        if (!user.getPassword().equals(password)) {
            throw new BusinessException("用户名或密码错误");
        }
        if (!"ACTIVE".equals(user.getStatus())) {
            throw new BusinessException("账号已被禁用");
        }
        return user;
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("用户不存在"));
    }

    @Override
    public User updateUser(User user) {
        User existUser = getUserById(user.getId());
        if (user.getNickname() != null) {
            existUser.setNickname(user.getNickname());
        }
        if (user.getPhone() != null) {
            if (!existUser.getPhone().equals(user.getPhone()) && 
                userRepository.existsByPhone(user.getPhone())) {
                throw new BusinessException("手机号已存在");
            }
            existUser.setPhone(user.getPhone());
        }
        if (user.getEmail() != null) {
            if (!existUser.getEmail().equals(user.getEmail()) && 
                userRepository.existsByEmail(user.getEmail())) {
                throw new BusinessException("邮箱已存在");
            }
            existUser.setEmail(user.getEmail());
        }
        if (user.getAvatar() != null) {
            existUser.setAvatar(user.getAvatar());
        }
        return userRepository.save(existUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = getUserById(id);
        user.setStatus("DELETED");
        userRepository.save(user);
    }
}
