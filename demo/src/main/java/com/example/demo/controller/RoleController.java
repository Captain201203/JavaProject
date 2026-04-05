package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.RoleModel;
import com.example.demo.service.RoleService;

@RestController
@RequestMapping("/api/roles")
@CrossOrigin(origins = "*") // Hoặc địa chỉ Next.js của bạn
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public List<RoleModel> getAll() {
        return roleService.getAllRoles();
    }

    @PostMapping
    public RoleModel create(@RequestBody RoleModel role) {
        return roleService.createRole(role);
    }

    @PutMapping("/{id}")
    public RoleModel update(@PathVariable String id, @RequestBody RoleModel role) {
        return roleService.updateRole(id, role);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        roleService.deleteRole(id);
        return ResponseEntity.ok("Xóa thành công!");
    }
}