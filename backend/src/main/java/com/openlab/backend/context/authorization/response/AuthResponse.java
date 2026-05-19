package com.openlab.backend.context.authorization.response;

import lombok.Data;

@Data
public class AuthResponse {
    private String access;
    private String refresh;
}
