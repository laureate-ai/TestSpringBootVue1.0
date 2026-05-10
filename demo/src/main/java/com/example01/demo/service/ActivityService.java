package com.example01.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example01.demo.entity.Activity;

import java.util.List;

public interface ActivityService extends IService<Activity> {
    // 1. 创建活动
    boolean createActivity(Activity activity);

    // 2. 审核活动
    boolean auditActivity(Long activityId, String auditStatus);

    // 3. 条件查询活动列表（筛选/搜索）
    List<Activity> listActivities(String type, String keyword, String status);
}
