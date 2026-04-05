package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.demo.model.RoleModel;
import java.util.Optional;

public interface RoleRepository extends MongoRepository<RoleModel, String> {
    // Tìm kiếm Role theo mã loại (VD: ADMIN)
    Optional<RoleModel> findByRoleType(String roleType);
}