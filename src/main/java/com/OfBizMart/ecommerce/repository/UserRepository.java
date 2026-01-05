package com.OfBizMart.ecommerce.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.OfBizMart.ecommerce.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByEmail(String email);
}
