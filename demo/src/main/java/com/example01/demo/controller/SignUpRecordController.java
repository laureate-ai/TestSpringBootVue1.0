package com.example01.demo.controller;

import com.example01.demo.entity.SignUpRecord;
import com.example01.demo.service.SignUpRecordService;
import com.example01.demo.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/signUp")
public class SignUpRecordController {

    @Autowired
    private SignUpRecordService signUpRecordService;

    // ====================== 基础CRUD（你已写的，我补全） ======================
    @GetMapping("/list")
    public Result<List<SignUpRecord>> list() {
        return Result.success(signUpRecordService.list());
    }

    @GetMapping("/{recordId}")
    public Result<SignUpRecord> getById(@PathVariable Long recordId) {
        return Result.success(signUpRecordService.getById(recordId));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody SignUpRecord record) {
        signUpRecordService.save(record);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody SignUpRecord record) {
        signUpRecordService.updateById(record);
        return Result.success();
    }

    @DeleteMapping("/{recordId}")
    public Result<Void> delete(@PathVariable Long recordId) {
        signUpRecordService.removeById(recordId);
        return Result.success();
    }

    // ====================== 功能3：活动报名与取消 ======================
    // 1. 学生报名活动
    @PostMapping("/enroll")
    public Result<Void> enroll(@RequestBody SignUpRecord signUpRecord) {
        signUpRecordService.enroll(signUpRecord);
        return Result.success();
    }

    // 2. 学生取消报名
    @DeleteMapping("/cancel/{recordId}")
    public Result<Void> cancel(@PathVariable Long recordId) {
        signUpRecordService.cancel(recordId);
        return Result.success();
    }

    // 3. 学生查询自己的报名列表
    @GetMapping("/myList/{userId}")
    public Result<List<SignUpRecord>> myList(@PathVariable Long userId) {
        return Result.success(signUpRecordService.getMyList(userId));
    }

    // 4. 管理员/负责人查询某活动的报名列表
    @GetMapping("/activityList/{activityId}")
    public Result<List<SignUpRecord>> activityList(@PathVariable Long activityId) {
        return Result.success(signUpRecordService.getActivityList(activityId));
    }
}