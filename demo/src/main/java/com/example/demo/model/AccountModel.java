package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Document(collection = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class AccountModel {
    @Id
    private String accountId;
    private String username;
    private String password;
    
    private String roleId; // ✨ Lưu ID của Role từ bảng Roles
    @Transient // Annotation này báo cho MongoDB KHÔNG lưu trường này xuống DB
    private RoleModel roleDetails;
}
