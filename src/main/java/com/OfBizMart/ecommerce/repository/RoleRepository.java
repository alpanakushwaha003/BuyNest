package com.OfBizMart.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.OfBizMart.ecommerce.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
