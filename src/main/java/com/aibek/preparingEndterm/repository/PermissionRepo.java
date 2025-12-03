package com.aibek.preparingEndterm.repository;

import com.aibek.preparingEndterm.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepo extends JpaRepository<Permission, Long> {
    Permission findByName(String name);
}
