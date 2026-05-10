package com.example01.demo.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example01.demo.entity.SignUpRecord;
import com.example01.demo.mapper.SignUpRecordMapper;
import org.springframework.stereotype.Service; // 必须导入这个

import java.util.List;

// 必须加 @Service 注解！
@Service
public class SignUpRecordServiceImpl extends ServiceImpl<SignUpRecordMapper, SignUpRecord> implements SignUpRecordService {

    @Override
    public boolean enroll(SignUpRecord signUpRecord) {
        return false;
    }

    @Override
    public boolean cancel(Long recordId) {
        return false;
    }

    @Override
    public List<SignUpRecord> getMyList(Long userId) {
        return List.of();
    }

    @Override
    public List<SignUpRecord> getActivityList(Long activityId) {
        return List.of();
    }
}


