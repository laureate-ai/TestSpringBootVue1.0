package com.example01.demo.entity;

public class Activity {
    // 活动唯一标识
    private Long activityId;
    // 活动标题
    private String title;
    // 活动类型
    private String activityType;
    // 活动地点
    private String location;
    // 最大参与人数
    private Integer maxParticipants;
    // 志愿时长
    private Double volunteerHours;
    // 开始时间
    private String startTime;
    // 结束时间
    private String endTime;
    // 审核状态
    private String auditStatus;

    // getter & setter
    public Long getActivityId() { return activityId; }
    public void setActivityId(Long activityId) { this.activityId = activityId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getActivityType() { return activityType; }
    public void setActivityType(String activityType) { this.activityType = activityType; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getMaxParticipants() { return maxParticipants; }
    public void setMaxParticipants(Integer maxParticipants) { this.maxParticipants = maxParticipants; }
    public Double getVolunteerHours() { return volunteerHours; }
    public void setVolunteerHours(Double volunteerHours) { this.volunteerHours = volunteerHours; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public String getAuditStatus() { return auditStatus; }
    public void setAuditStatus(String auditStatus) { this.auditStatus = auditStatus; }
}