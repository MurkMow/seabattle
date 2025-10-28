package com.seabattle.Course_work.repository;

import com.seabattle.Course_work.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RoleRepository extends JpaRepository<Role, Long> {
}