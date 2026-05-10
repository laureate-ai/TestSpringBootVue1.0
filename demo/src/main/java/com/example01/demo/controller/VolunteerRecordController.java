package com.example01.demo.controller;

import com.example01.demo.entity.VolunteerRecord;
import com.example01.demo.service.VolunteerRecordService;
import com.example01.demo.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/volunteer")
public class VolunteerRecordController {

    @Autowired
    private VolunteerRecordService volunteerRecordService;

    // ========== 基础CRUD ==========
    @GetMapping("/list")
    public Result<List<VolunteerRecord>> list() {
        return Result.success(volunteerRecordService.list());
    }

    @GetMapping("/{recordId}")
    public Result<VolunteerRecord> getById(@PathVariable Long recordId) {
        return Result.success(volunteerRecordService.getById(recordId));
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody VolunteerRecord record) {
        volunteerRecordService.save(record);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody VolunteerRecord record) {
        volunteerRecordService.updateById(record);
        return Result.success();
    }

    @DeleteMapping("/{recordId}")
    public Result<Void> delete(@PathVariable Long recordId) {
        volunteerRecordService.removeById(recordId);
        return Result.success();
    }

    // ========== 功能5：志愿时长自动计算 ==========
    // 1. 自动计算活动时长（基于签到/签退时间）
    @PostMapping("/calculate/{activityId}")
    public Result<Void> calculateDuration(@PathVariable Long activityId) {
        volunteerRecordService.calculateDuration(activityId);
        return Result.success();
    }

    // 2. 管理员手动调整时长
    @PutMapping("/adjust")
    public Result<Void> adjustDuration(@RequestBody VolunteerRecord volunteerRecord) {
        volunteerRecordService.adjustDuration(volunteerRecord);
        return Result.success();
    }

    // 3. 管理员审核调整记录
    @PutMapping("/audit")
    public Result<Void> auditAdjust(
            @RequestParam Long recordId,
            @RequestParam String auditStatus) {
        volunteerRecordService.auditAdjust(recordId, auditStatus);
        return Result.success();
    }

    // 4. 查询用户的志愿时长记录
    @GetMapping("/user/{userId}")
    public Result<List<VolunteerRecord>> getUserRecords(@PathVariable Long userId) {
        return Result.success(volunteerRecordService.getUserRecords(userId));
    }

    // 5. 查询某个活动的所有时长记录
    @GetMapping("/activity/{activityId}")
    public Result<List<VolunteerRecord>> getActivityRecords(@PathVariable Long activityId) {
        return Result.success(volunteerRecordService.getActivityRecords(activityId));
    }

    // ========== 功能6：时长认证与查询 ==========
    // 1. 学生查询自己的志愿时长明细（和上面getUserRecords复用，也可以单独写）
    @GetMapping("/detail/{userId}")
    public Result<List<VolunteerRecord>> getUserDurationDetail(@PathVariable Long userId) {
        return Result.success(volunteerRecordService.getUserRecords(userId));
    }

    // 2. 学生查询自己的总志愿时长
    @GetMapping("/total/{userId}")
    public Result<Integer> getUserTotalDuration(@PathVariable Long userId) {
        return Result.success(volunteerRecordService.getUserTotalDuration(userId));
    }

    // 3. 学生提交时长申诉
    @PostMapping("/appeal")
    public Result<Void> submitAppeal(@RequestBody VolunteerRecord volunteerRecord) {
        volunteerRecordService.submitAppeal(volunteerRecord);
        return Result.success();
    }

    // 4. 管理员审核申诉
    @PutMapping("/auditAppeal")
    public Result<Void> auditAppeal(
            @RequestParam Long recordId,
            @RequestParam String auditStatus) {
        volunteerRecordService.auditAppeal(recordId, auditStatus);
        return Result.success();
    }

    // 5. 管理员查询所有申诉记录
    @GetMapping("/appeal/list")
    public Result<List<VolunteerRecord>> getAppealList() {
        return Result.success(volunteerRecordService.getAppealList());
    }
}