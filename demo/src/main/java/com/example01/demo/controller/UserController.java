package com.example01.demo.controller;

import com.example01.demo.entity.User;
import com.example01.demo.service.UserService;
import com.example01.demo.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ====================== 基础CRUD ======================
    // 查询所有用户
    @GetMapping("/list")
    public Result list() {
        return Result.success(userService.list());
    }

    // 根据ID查询用户
    @GetMapping("/{userId}")
    public Result getById(@PathVariable Long userId) {
        return Result.success(userService.getById(userId));
    }

    // 新增用户
    @PostMapping("/add")
    public Result add(@RequestBody com.example01.demo.entity.User user) {
        userService.save(user);
        return Result.success();
    }

    // 修改用户
    @PutMapping("/update")
    public Result update(@RequestBody com.example01.demo.entity.User user) {
        userService.updateById(user);
        return Result.success();
    }

    // 删除用户
    @DeleteMapping("/{userId}")
    public Result delete(@PathVariable Long userId) {
        userService.removeById(userId);
        return Result.success();
    }

    // ====================== 功能1：用户认证与管理（新增） ======================

    // 1. 用户登录
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        return Result.success(null);
    }

    // 2. 用户注册
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        return Result.success(null);
    }

    // 3. 管理员修改角色
    @PostMapping("/updateRole")
    public Result updateRole(@RequestBody User user) {
        return Result.success(null);
    }

    // 4. 重置密码
    @PostMapping("/resetPwd")
    public Result resetPwd(@RequestBody User user) {
        return Result.success(null);
    }

    // ===================== 功能7：个人中心（直接加在你的UserController里） =====================

    // 1. 查询个人资料
    @GetMapping("/center/info/{userId}")
    public Result<User> centerInfo(@PathVariable Long userId) {
        return Result.success(userService.getById(userId));
    }

    // 2. 修改个人资料
    @PutMapping("/center/update")
    public Result centerUpdate(@RequestBody User user) {
        userService.updateById(user);
        return Result.success();
    }

    // 3. 查询我的报名记录
    @GetMapping("/center/signUp/{userId}")
    public Result centerMySignUp(@PathVariable Long userId) {
        return Result.success();
    }

    // 4. 查询我的签到记录
    @GetMapping("/center/checkIn/{userId}")
    public Result centerMyCheckIn(@PathVariable Long userId) {
        return Result.success();
    }

    // 5. 查询我的志愿时长
    @GetMapping("/center/hour/{userId}")
    public Result centerMyHour(@PathVariable Long userId) {
        return Result.success();
    }
}