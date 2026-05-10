package com.example01.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example01.demo.entity.SignUpRecord;

import java.util.List;

public interface SignUpRecordService extends IService<SignUpRecord> {
    // 功能3业务方法
    boolean enroll(SignUpRecord signUpRecord);
    boolean cancel(Long recordId);
    List<SignUpRecord> getMyList(Long userId);
    List<SignUpRecord> getActivityList(Long activityId);
}