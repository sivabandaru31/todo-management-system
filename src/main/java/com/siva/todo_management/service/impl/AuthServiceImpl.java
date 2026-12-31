package com.siva.todo_management.service.impl;

import com.siva.todo_management.dto.JwtAuthResponse;
import com.siva.todo_management.dto.LoginDto;
import com.siva.todo_management.dto.RegisterDto;
import com.siva.todo_management.entity.Role;
import com.siva.todo_management.exception.TodoAPIException;
import com.siva.todo_management.repository.RoleRepository;
import com.siva.todo_management.repository.UserRepository;
import com.siva.todo_management.security.JwtTokenProvider;
import com.siva.todo_management.service.AuthService;
//import lombok.AllArgsConstructor;
//import lombok.NoArgsConstructor;
//import lombok.RequiredArgsConstructor;
//import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.siva.todo_management.entity.User;

import java.util.Optional;
import java.util.Set;

import java.util.HashSet;


@Service
//@AllArgsConstructor
//@NoArgsConstructor
//@RequiredArgsConstructor
public  class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final  PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;


    public AuthServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtTokenProvider jwtTokenProvider) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }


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

//        Set<Role>  roles=new HashSet<>();
//        Role userRole= roleRepository.findByName("ROLE_USER");
//        roles.add(userRole);
//        user.setRoles(roles);

        Set<Role> roles = new HashSet<>();

        Role userRole = roleRepository.findByName("ROLE_USER");

        if (userRole == null) {
            userRole = new Role();
            userRole.setName("ROLE_USER");
            userRole = roleRepository.save(userRole);
        }

        roles.add(userRole);
        user.setRoles(roles);

        userRepository.save(user);


        return "User Registered Successfully!. " ;
    }

    @Override
    public JwtAuthResponse login(LoginDto loginDto) {


      Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDto.getUsernameOrEmail(),
                loginDto.getPassword()
        ));

        SecurityContextHolder.getContext().setAuthentication(authentication);


        String token= jwtTokenProvider.generateToken(authentication);
        Optional<User> userOptional=userRepository.findByUsernameOrEmail(loginDto.getUsernameOrEmail(),
                loginDto.getUsernameOrEmail());


        String role=null;
        if(userOptional.isPresent()){
            User loggedInUser=userOptional.get();
           Optional<Role> optionalRole= loggedInUser.getRoles().stream().findFirst();

           if(optionalRole.isPresent()){
               Role userRole=optionalRole.get();
               role=userRole.getName();
           }
        }

        JwtAuthResponse jwtAuthResponse= new JwtAuthResponse();
        jwtAuthResponse.setRole(role);
        jwtAuthResponse.setAccessToken(token);
        return jwtAuthResponse;
    }
}
