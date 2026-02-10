package org.president.todoappsecurity.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.president.todoappsecurity.Entity.Role;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String token;

}
