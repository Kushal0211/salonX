package com.user_service.payload.request;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class UserRequest {
    private String username;
    private Boolean enabled;
    private String firstName;
    private String lastName;
    private String email;
    private List<Credentials> credentials = new ArrayList<>();
    private List<String> realmRoles  = new ArrayList<>();
}
