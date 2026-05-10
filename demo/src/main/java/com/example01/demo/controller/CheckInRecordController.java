package com.example01.demo.controller;

import com.example01.demo.entity.CheckInRecord;
import com.example01.demo.service.CheckInRecordService;
import com.example01.demo.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/checkIn")
public class CheckInRecordController {

    @Autowired
    private CheckInRecordService checkInRecordService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(checkInRecordService.list());
    }

    @GetMapping("/{checkId}")
    public Result getById(@PathVariable Long checkId) {
        return Result.success(checkInRecordService.getById(checkId));
    }

    @PostMapping("/add")
    public Result add(@RequestBody CheckInRecord record) {
        checkInRecordService.save(record);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody CheckInRecord record) {
        checkInRecordService.updateById(record);
        return Result.success();
    }

    @DeleteMapping("/{checkId}")
    public Result delete(@PathVariable Long checkId) {
        checkInRecordService.removeById(checkId);
        return Result.success();
    }

    // ==================== 功能4：签到、签退、记录查询 ====================
    // 1. 学生签到
    @PostMapping("/in")
    public Result checkIn(@RequestBody CheckInRecord checkInRecord) {
        checkInRecordService.checkIn(checkInRecord);
        return Result.success();
    }

    // 2. 学生签退
    @PostMapping("/out")
    public Result checkOut(@RequestBody CheckInRecord checkInRecord) {
        checkInRecordService.checkOut(checkInRecord);
        return Result.success();
    }

    // 3. 查询我的签到记录
    @GetMapping("/myRecord/{userId}")
    public Result getMyCheckRecord(@PathVariable Long userId) {
        return Result.success(checkInRecordService.getMyRecord(userId));
    }

    // 4. 查询某个活动的所有签到记录
    @GetMapping("/activity/{activityId}")
    public Result getCheckByActivity(@PathVariable Long activityId) {
        return Result.success(checkInRecordService.getByActivity(activityId));
    }

    // 5. 管理员查看签到统计
    @GetMapping("/statistics/{activityId}")
    public Result getCheckStatistics(@PathVariable Long activityId) {
        return Result.success(checkInRecordService.getStatistics(activityId));
    }
}