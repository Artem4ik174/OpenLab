package com.openlab.backend.context.authorization.response;

import com.openlab.backend.entity.User;
import lombok.Data;

@Data
public class IdentityResponse {
    private Long id;
    private String login;
    private String firstname;
    private String lastname;

    public static IdentityResponse fromUser(User user) {
        IdentityResponse instance = new IdentityResponse();
        instance.id = user.getId();
        instance.login = user.getLogin();
        instance.firstname = user.getFirstname();
        instance.lastname = user.getLastname();

        return instance;
    }
}
