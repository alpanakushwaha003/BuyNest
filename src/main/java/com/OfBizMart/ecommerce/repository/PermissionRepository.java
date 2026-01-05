package com.OfBizMart.ecommerce.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.OfBizMart.ecommerce.entity.Permission;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
}

