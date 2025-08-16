package com.user_service.payload.request;


import lombok.Data;

@Data
public class Credentials {
    private String type;
    private String value;
    private boolean temporary;
}
