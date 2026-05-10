package com.example01.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example01.demo.entity.Notification;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface NotificationMapper extends BaseMapper<Notification> {
}
