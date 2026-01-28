package com.example.rbac.security;

import com.example.rbac.service.RBACService;
import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class CustomPermissionEvaluator implements PermissionEvaluator {

    private final RBACService rbacService;

    public CustomPermissionEvaluator(RBACService rbacService) {
        this.rbacService = rbacService;
    }

    // Check permission on target domain object
    @Override
    public boolean hasPermission(Authentication auth, Object targetDomainObject, Object permission) {
        Long userId = Long.parseLong(auth.getName()); // Using username as userId
        return rbacService.userHasPermission(userId, permission.toString());
    }

    // Check permission using targetId and type
    @Override
    public boolean hasPermission(Authentication auth, Serializable targetId, String targetType, Object permission) {
        Long userId = Long.parseLong(auth.getName());
        return rbacService.userHasPermission(userId, permission.toString());
    }
}