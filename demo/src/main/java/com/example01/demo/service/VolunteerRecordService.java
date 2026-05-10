package com.example01.demo.service;

import com.example01.demo.entity.VolunteerRecord;
import java.util.List;

public interface VolunteerRecordService {
    // 基础CRUD
    List<VolunteerRecord> list();
    VolunteerRecord getById(Long id);
    boolean save(VolunteerRecord entity);
    boolean updateById(VolunteerRecord entity);
    boolean removeById(Long id);

    // ========== 功能5 ==========
    boolean calculateDuration(Long activityId);
    boolean adjustDuration(VolunteerRecord volunteerRecord);
    boolean auditAdjust(Long recordId, String auditStatus);
    List<VolunteerRecord> getUserRecords(Long userId);
    List<VolunteerRecord> getActivityRecords(Long activityId);

    // ========== 功能6 ==========
    Integer getUserTotalDuration(Long userId);
    boolean submitAppeal(VolunteerRecord volunteerRecord);
    boolean auditAppeal(Long recordId, String auditStatus);
    List<VolunteerRecord> getAppealList();
}