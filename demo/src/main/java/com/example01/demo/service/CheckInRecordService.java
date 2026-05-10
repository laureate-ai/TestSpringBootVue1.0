package com.example01.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example01.demo.entity.CheckInRecord;

import java.util.List;

public interface CheckInRecordService extends IService<CheckInRecord> {
    // 签到
    boolean checkIn(CheckInRecord record);

    // 签退
    boolean checkOut(CheckInRecord record);

    // 我的签到记录
    List<CheckInRecord> getMyRecord(Long userId);

    // 活动签到记录
    List<CheckInRecord> getByActivity(Long activityId);

    // 签到统计
    Object getStatistics(Long activityId);

}