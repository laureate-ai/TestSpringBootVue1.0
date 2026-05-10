package com.example01.demo.entity;

public class VolunteerRecord {
    // 时长记录ID
    private Long recordId;
    // 用户ID
    private Long userId;
    // 活动ID
    private Long activityId;
    // 获得时长
    private Double earnedHours;
    // 认证状态
    private String verifyStatus;

    // getter & setter
    public Long getRecordId() { return recordId; }
    public void setRecordId(Long recordId) { this.recordId = recordId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public Double getEarnedHours() { return earnedHours; }
    public void setEarnedHours(Double earnedHours) { this.earnedHours = earnedHours; }
    public String getVerifyStatus() { return verifyStatus; }
    public void setVerifyStatus(String verifyStatus) { this.verifyStatus = verifyStatus; }
}
