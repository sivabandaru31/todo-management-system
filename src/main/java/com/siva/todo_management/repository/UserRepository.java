package com.siva.todo_management.repository;

import com.siva.todo_management.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
//import com.siva.todo_management.repository.User;

public interface UserRepository  extends JpaRepository<User,Long> {


    Optional<User> findByUsername(String username);


    Boolean existsByEmail(String email);



    Optional<User> findByUsernameOrEmail(String username, String email);

    Boolean existsByUsername(String username);
}
