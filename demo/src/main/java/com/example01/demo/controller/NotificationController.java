package com.example01.demo.controller;

import com.example01.demo.entity.Notification;
import com.example01.demo.service.NotificationService;
import com.example01.demo.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(notificationService.list());
    }

    @GetMapping("/{notificationId}")
    public Result getById(@PathVariable Long notificationId) {
        return Result.success(notificationService.getById(notificationId));
    }

    @PostMapping("/add")
    public Result add(@RequestBody Notification notification) {
        notificationService.save(notification);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Notification notification) {
        notificationService.updateById(notification);
        return Result.success();
    }

    @DeleteMapping("/{notificationId}")
    public Result delete(@PathVariable Long notificationId) {
        notificationService.removeById(notificationId);
        return Result.success();
    }
}
