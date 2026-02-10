package org.president.todoappsecurity.Service;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.president.todoappsecurity.DTO.AuthResponse;
import org.president.todoappsecurity.DTO.UserDTO;
import org.president.todoappsecurity.DTO.RegistreRequest;
import org.president.todoappsecurity.DTO.AuthRequest;

import java.util.List;

public interface Authservice {
    UserDTO register(RegistreRequest request);
    AuthResponse Login(AuthRequest request);
    List<UserDTO> getAllUsers();
}
