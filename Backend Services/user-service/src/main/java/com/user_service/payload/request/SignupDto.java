package com.user_service.payload.request;

import com.user_service.domain.UserRole;
import lombok.Data;

@Data
public class SignupDto {
    private String email;
    private String password;
    private String phone;
    private String username;
    private String fullname;
    private UserRole role;
}
