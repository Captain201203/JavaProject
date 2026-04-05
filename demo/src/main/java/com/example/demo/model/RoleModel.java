package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "roles")
public class RoleModel {
    @Id
    private String roleId;     // ID tự sinh hoặc bạn tự đặt (VD: R01, R02)
    private String roleName;   // Tên hiển thị (VD: Quản trị viên, Giảng viên)
    private String roleType;   // Mã định danh cho Code (VD: ADMIN, TEACHER, STUDENT)
    private String description; // Mô tả ngắn gọn về vai trò
}