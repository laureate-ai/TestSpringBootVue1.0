package com.example01.demo.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example01.demo.entity.User;
import com.example01.demo.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public boolean register(User user) {
        return this.save(user);
    }

    @Override
    public User login(String username, String password) {
        return null;
    }

    @Override
    public boolean resetPassword(Long userId, String newPassword) {
        return false;
    }

    @Override
    public boolean updateRole(Long userId, String newRole) {
        return false;
    }

    @Override
    public User getById(Long userId) {
        return null;
    }

    @Override
    public boolean updateById(User user) {
        return false;
    }
}