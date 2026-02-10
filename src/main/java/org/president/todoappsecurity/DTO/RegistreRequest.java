package org.president.todoappsecurity.DTO;

import lombok.Data;

@Data
public class RegistreRequest {
    private String username;
    private String email;
    private String password;
}
