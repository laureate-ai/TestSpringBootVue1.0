package com.example01.demo.service;



import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example01.demo.entity.Notification;
import com.example01.demo.mapper.NotificationMapper;
import org.springframework.stereotype.Service; // 必须导入这个

// 必须加 @Service 注解！
@Service
public class NotificationServiceImpl extends ServiceImpl<NotificationMapper, Notification> implements NotificationService {

}

