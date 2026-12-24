package com.siva.todo_management.service.impl;

import com.siva.todo_management.dto.RegisterDto;
import com.siva.todo_management.entity.Role;
import com.siva.todo_management.exception.TodoAPIException;
import com.siva.todo_management.repository.RoleRepository;
import com.siva.todo_management.repository.UserRepository;
import com.siva.todo_management.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.siva.todo_management.entity.User;
import java.util.Set;

import java.util.HashSet;


@Service
@AllArgsConstructor
public  class AuthServiceImpl implements AuthService {

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;


    @Override
    public String register(RegisterDto registerDto) {
        //check username is alredy existing or not
        //userRepository.existByUsername(registerDto.getUsername())
        if(userRepository.existsByUsername(registerDto.getUsername())){
            throw new TodoAPIException(HttpStatus.BAD_REQUEST,"username is alredy exist");
        }

        //check email alredy exist or not

        if(userRepository.existsByEmail(registerDto.getEmail())){
            throw new TodoAPIException(HttpStatus.BAD_REQUEST,"Email is alredy exit");
        }

        User user=new User();

        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Set<Role>  roles=new HashSet<>();
        Role userRole= roleRepository.findByName("ROLE_USER");
        roles.add(userRole);
        user.setRoles(roles);

        userRepository.save(user);


        return "User Registered Successfully!. " ;
    }
}
