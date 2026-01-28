package com.example.rbac.repository;

import com.example.rbac.entity.RolePermission;
import com.example.rbac.entity.Role;
import com.example.rbac.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RolePermissionRepository extends JpaRepository<RolePermission, Long> {
    Optional<RolePermission> findByRoleAndPermission(Role role, Permission permission);
}