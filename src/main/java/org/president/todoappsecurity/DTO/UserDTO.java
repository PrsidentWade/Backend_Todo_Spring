package org.president.todoappsecurity.DTO;

import lombok.Data;
import org.president.todoappsecurity.Entity.Role;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private Role role;

}
