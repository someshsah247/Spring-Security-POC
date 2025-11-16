package com.learn.springsecurity.repository;

import com.learn.springsecurity.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepo extends JpaRepository<EmployeeEntity,Long> {
    Optional<EmployeeEntity> findByUsername(String username);
}
