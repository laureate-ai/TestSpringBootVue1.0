package com.example01.demo.entity;

public class User {
    // 用户唯一标识
    private Long userId;
    // 登录账号
    private String username;
    // 加密密码
    private String password;
    // 真实姓名
    private String realName;
    // 学号
    private String studentId;
    // 角色：学生/负责人/管理员
    private String role;
    // 累计志愿时长
    private Double totalVolunteerHours;

    // getter & setter
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Double getTotalVolunteerHours() { return totalVolunteerHours; }
    public void setTotalVolunteerHours(Double totalVolunteerHours) { this.totalVolunteerHours = totalVolunteerHours; }
}