package com.example01.demo.entity;

public class CheckInRecord {
    // 签到ID
    private Long checkId;
    // 用户ID
    private Long userId;
    // 活动ID
    private Long activityId;
    // 签到时间
    private String checkInTime;
    // 签到类型
    private String checkInType;

    // getter & setter
    public Long getCheckId() { return checkId; }
    public void setCheckId(Long checkId) { this.checkId = checkId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public String getCheckInTime() { return checkInTime; }
    public void setCheckInTime(String checkInTime) { this.checkInTime = checkInTime; }
    public String getCheckInType() { return checkInType; }
    public void setCheckInType(String checkInType) { this.checkInType = checkInType; }
}
