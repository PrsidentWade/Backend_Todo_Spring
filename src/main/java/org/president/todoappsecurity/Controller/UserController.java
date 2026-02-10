package org.president.todoappsecurity.Controller;

import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.president.todoappsecurity.DTO.AuthRequest;
import org.president.todoappsecurity.DTO.AuthResponse;
import org.president.todoappsecurity.DTO.RegistreRequest;
import org.president.todoappsecurity.DTO.UserDTO;
import org.president.todoappsecurity.Service.AuthServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor

public class UserController {
    private final AuthServiceImpl authService;

    @PostMapping("/register")
    public UserDTO registre(@RequestBody RegistreRequest request) {
        return authService.register(request);
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody  AuthRequest request) {
        return authService.Login(request);
    }

    @GetMapping("/users")
    public List<UserDTO> getAllUsers() {
            return authService.getAllUsers();
    }
}
