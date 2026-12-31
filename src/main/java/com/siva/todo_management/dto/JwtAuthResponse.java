//package com.siva.todo_management.dto;
//
//
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Setter
//@Getter
//@NoArgsConstructor
//@AllArgsConstructor
//public class JwtAuthResponse {
//
//    private String accessToken;
//    private String tokenTypen="Bearer";
//
//    public void setRole(String role) {
//    }
//}



package com.siva.todo_management.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class JwtAuthResponse {

    private String accessToken;
    private String tokenTypen = "Bearer";
    private String role;
}
