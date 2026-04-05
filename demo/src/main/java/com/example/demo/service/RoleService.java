package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.RoleModel;
import com.example.demo.repository.RoleRepository;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public List<RoleModel> getAllRoles() {
        return roleRepository.findAll();
    }

    public RoleModel getRoleById(String id) {
        return roleRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy Role!"));
    }

    public RoleModel createRole(RoleModel role) {
        return roleRepository.save(role);
    }

    public RoleModel updateRole(String id, RoleModel roleDetails) {
        RoleModel role = getRoleById(id);
        role.setRoleName(roleDetails.getRoleName());
        role.setRoleType(roleDetails.getRoleType());
        role.setDescription(roleDetails.getDescription());
        return roleRepository.save(role);
    }

    public void deleteRole(String id) {
        roleRepository.deleteById(id);
    }
}