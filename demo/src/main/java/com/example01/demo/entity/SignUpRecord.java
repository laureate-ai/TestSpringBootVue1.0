package com.example01.demo.entity;

public class SignUpRecord {
    // 报名记录ID
    private Long recordId;
    // 用户ID
    private Long userId;
    // 活动ID
    private Long activityId;
    // 报名时间
    private String signUpTime;
    // 报名状态
    private String signUpStatus;

    // getter & setter
    public Long getRecordId() { return recordId; }
    public void setRecordId(Long recordId) { this.recordId = recordId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public String getSignUpTime() { return signUpTime; }
    public void setSignUpTime(String signUpTime) { this.signUpTime = signUpTime; }
    public String getSignUpStatus() { return signUpStatus; }
    public void setSignUpStatus(String signUpStatus) { this.signUpStatus = signUpStatus; }
}
