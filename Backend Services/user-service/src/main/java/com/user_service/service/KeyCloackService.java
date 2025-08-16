package com.user_service.service;


import com.user_service.payload.request.Credentials;
import com.user_service.payload.request.SignupDto;
import com.user_service.payload.request.UserRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class KeyCloackService {
    private static final String KEYCLOACK_BASE_URI = "http://localhost:8080";
    private static final String KEYCLOACK_ADMIN_API = KEYCLOACK_BASE_URI + "/admin/realms/master/users";
    private static final String TOKEN_URL = KEYCLOACK_BASE_URI + "/realms/master/protocol/openid-connect/token";

    private static final String CLIENT_ID = "booking-service";
    private static final String CLIENT_SECRET = "jKzLCxom0KQNDQEOW9PvGP061s1TJgrv";
    private static final String GRANT_TYPE = "password";
    private static final String username = "admin";
    private static final String password = "admin123";
    private static final String clientId = "452c1206-57e0-495a-915b-aa181826c3bd";

    private final RestTemplate restTemplate;

    public void createUser(SignupDto signupDto){
        String ACCESS_TOKEN = "";

        Credentials credentials = new Credentials();
        credentials.setTemporary(false);
        credentials.setType("password");
        credentials.setValue(signupDto.getPassword());

        UserRequest userRequest = new UserRequest();
        userRequest.getCredentials().add(credentials);
        userRequest.setEmail(signupDto.getEmail());
        userRequest.setEnabled(true);
        userRequest.setUsername(signupDto.getUsername());

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.setBearerAuth(ACCESS_TOKEN);

        HttpEntity<UserRequest> requestEntity = new HttpEntity<>(userRequest,httpHeaders);

        try{
            ResponseEntity<String> response = restTemplate.exchange(
                    KEYCLOACK_ADMIN_API,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );
            System.out.println("User created succesfully");

            KeycloackUserDto user = fetchFirstUserByUserName(
                    signupDto.getUsername(),
                    ACCESS_TOKEN
            );

            KeycloackRole role = getRoleByName(
                    clientId,
                    ACCESS_TOKEN,
                    signupDto.getRole().toString()
            );
        }
    }
}
