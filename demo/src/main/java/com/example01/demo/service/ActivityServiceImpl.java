package com.example01.demo.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example01.demo.entity.Activity;
import com.example01.demo.mapper.ActivityMapper;
import org.springframework.stereotype.Service; // 必须导入这个

import java.util.List;

// 必须加 @Service 注解！
@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {
    @Override
    public boolean createActivity(Activity activity) {
        // 方法体可以先留空，或者直接调用默认的save方法
        return this.save(activity);
    }

    @Override
    public boolean auditActivity(Long activityId, String auditStatus) {
        return false;
    }

    @Override
    public List<Activity> listActivities(String type, String keyword, String status) {
        return List.of();
    }
}