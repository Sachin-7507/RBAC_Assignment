package com.example.rbac.service;

import com.example.rbac.entity.*;
import com.example.rbac.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RBACService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PermissionRepository permissionRepository;

    @Autowired
    private RolePermissionRepository rolePermissionRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    // Create Role
    public Role createRole(String roleName) {
        Role role = new Role();
        role.setName(roleName);
        return roleRepository.save(role);
    }

    // Create Permission
    public Permission createPermission(String permissionName) {
        Permission permission = new Permission();
        permission.setName(permissionName);
        return permissionRepository.save(permission);
    }

    // Assign Permission to Role
    public RolePermission assignPermissionToRole(Long roleId, Long permissionId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("Permission not found"));
        RolePermission rp = new RolePermission();
        rp.setRole(role);
        rp.setPermission(permission);
        return rolePermissionRepository.save(rp);
    }

    // Assign Role to User
    public UserRole assignRoleToUser(Long userId, Long roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        UserRole ur = new UserRole();
        ur.setUserId(userId);
        ur.setRole(role);
        return userRoleRepository.save(ur);
    }

    // Check if user has permission
    public boolean userHasPermission(Long userId, String permissionName) {
        List<UserRole> userRoles = userRoleRepository.findByUserId(userId);
        for (UserRole ur : userRoles) {
            Role role = ur.getRole();
            for (RolePermission rp : rolePermissionRepository.findAll()) {
                if (rp.getRole().getId().equals(role.getId()) &&
                        rp.getPermission().getName().equals(permissionName)) {
                    return true;
                }
            }
        }
        return false;
    }
}