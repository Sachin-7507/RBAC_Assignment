package com.example.rbac.controller;

import com.example.rbac.entity.*;
import com.example.rbac.service.RBACService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RBACController {

    @Autowired
    private RBACService rbacService;

    // ROLES
    @PostMapping("/roles")
    @PreAuthorize("hasPermission(null, 'CREATE_ROLE')")
    public Role createRole(@RequestParam String name) {
        return rbacService.createRole(name);
    }

    // PERMISSIONS
    @PostMapping("/permissions")
    @PreAuthorize("hasPermission(null, 'CREATE_PERMISSION')") 
    public Permission createPermission(@RequestParam String name) {
        return rbacService.createPermission(name);
    }

    //ASSIGN PERMISSION TO ROLE 
    @PostMapping("/roles/{roleId}/permissions/{permissionId}")
    @PreAuthorize("hasPermission(null, 'ASSIGN_PERMISSION')") 
    public RolePermission assignPermissionToRole(
            @PathVariable Long roleId,
            @PathVariable Long permissionId
    ) {
        return rbacService.assignPermissionToRole(roleId, permissionId);
    }

    //ASSIGN ROLE TO USER 
    @PostMapping("/users/{userId}/roles/{roleId}")
    @PreAuthorize("hasPermission(null, 'ASSIGN_ROLE')")
    public UserRole assignRoleToUser(
            @PathVariable Long userId,
            @PathVariable Long roleId
    ) {
        return rbacService.assignRoleToUser(userId, roleId);
    }

    //SECURE DATA
    @GetMapping("/secure-data")
    @PreAuthorize("hasPermission(null, 'VIEW_SECURE_DATA')") 
    public String getSecureData() {
        return "This is secure data only accessible by authorized users.";
    }
}