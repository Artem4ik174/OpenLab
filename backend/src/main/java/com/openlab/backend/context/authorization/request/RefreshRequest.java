package com.openlab.backend.context.authorization.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RefreshRequest {
    @NotBlank(message = "Refresh-токен не может быть пустым")
    private String refresh;
}
