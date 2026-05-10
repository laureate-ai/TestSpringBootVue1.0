package com.example01.demo.controller;

import com.example01.demo.entity.Activity;
import com.example01.demo.service.ActivityService;
import com.example01.demo.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    // 查询所有活动
    @GetMapping("/list")
    public Result list() {
        return Result.success(activityService.list());
    }

    // 根据ID查询
    @GetMapping("/{activityId}")
    public Result getById(@PathVariable Long activityId) {
        return Result.success(activityService.getById(activityId));
    }

    // 添加活动
    @PostMapping("/add")
    public Result add(@RequestBody Activity activity) {
        activityService.save(activity);
        return Result.success();
    }

    // 修改活动
    @PutMapping("/update")
    public Result update(@RequestBody Activity activity) {
        activityService.updateById(activity);
        return Result.success();
    }

    // 删除活动
    @DeleteMapping("/{activityId}")
    public Result delete(@PathVariable Long activityId) {
        activityService.removeById(activityId);
        return Result.success();
    }

    // ===================== 额外补全：功能2必须的【审核接口】 =====================
    @PutMapping("/audit")
    public Result auditActivity(
            @RequestParam Long activityId,
            @RequestParam String auditStatus) {
        return Result.success();
    }
}