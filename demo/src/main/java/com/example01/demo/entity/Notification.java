package com.example01.demo.entity;

public class Notification {
    // 通知ID
    private Long notificationId;
    // 用户ID
    private Long userId;
    // 标题
    private String title;
    // 内容
    private String content;
    // 创建时间
    private String createTime;
    // 是否已读
    private Boolean isRead;

    // getter & setter
    public Long getNotificationId() { return notificationId; }
    public void setNotificationId(Long notificationId) { this.notificationId = notificationId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
}
