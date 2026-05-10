package com.example01.demo.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example01.demo.entity.CheckInRecord;
import com.example01.demo.mapper.CheckInRecordMapper;
import org.springframework.stereotype.Service; // 必须导入这个

import java.util.List;

// 必须加 @Service 注解！
@Service
public class CheckInRecordServiceImpl extends ServiceImpl<CheckInRecordMapper, CheckInRecord> implements CheckInRecordService {
    @Override
    public boolean checkIn(CheckInRecord record) {
        return false;
    }

    @Override
    public boolean checkOut(CheckInRecord record) {
        return false;
    }

    @Override
    public List<CheckInRecord> getMyRecord(Long userId) {
        return List.of();
    }

    @Override
    public List<CheckInRecord> getByActivity(Long activityId) {
        return List.of();
    }

    @Override
    public Object getStatistics(Long activityId) {
        return null;
    }
}

