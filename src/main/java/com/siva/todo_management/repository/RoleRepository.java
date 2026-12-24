package com.siva.todo_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.siva.todo_management.entity.Role;

public interface RoleRepository  extends JpaRepository<Role,Long> {
    Role findByName(String name);

}
