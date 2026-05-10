package com.example01.demo.service;

// 接口 UserService.java


import com.baomidou.mybatisplus.extension.service.IService;
import com.example01.demo.entity.User;

public interface UserService extends IService<User> {
    // 1. 学生注册
    boolean register(User user);
    // 2. 用户登录验证
    User login(String username, String password);
    // 3. 管理员重置用户密码
    boolean resetPassword(Long userId, String newPassword);
    // 4. 管理员更新用户角色
    boolean updateRole(Long userId, String newRole);

    // 功能7 个人中心（直接加接口）
    User getById(Long userId);
    boolean updateById(User user);
}
