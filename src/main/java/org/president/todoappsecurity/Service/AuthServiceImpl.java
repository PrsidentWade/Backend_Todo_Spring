package org.president.todoappsecurity.Service;

import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.president.todoappsecurity.DTO.AuthRequest;
import org.president.todoappsecurity.DTO.AuthResponse;
import org.president.todoappsecurity.DTO.RegistreRequest;
import org.president.todoappsecurity.DTO.UserDTO;
import org.president.todoappsecurity.Entity.Role;
import org.president.todoappsecurity.Entity.User;
import org.president.todoappsecurity.Mapper.UserMapper;
import org.president.todoappsecurity.Repository.UserRepository;
import org.president.todoappsecurity.Security.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements Authservice{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtUtils jwtUtil;
    private final  AuthenticationManager authManager;

    @Override
    public UserDTO register(RegistreRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        User savedUser = userRepository.save(user);
        return userMapper.toDT0(savedUser);
    }

    @Override
    public AuthResponse Login(AuthRequest request) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        UserDetails userDetails =
                new org.springframework.security.core.userdetails.User(
                        request.getUsername(),
                        "",
                        List.of()
                );
        String token = jwtUtil.generateToken(userDetails);
        return new AuthResponse(token);
    }



    // get ALL users
    @Override
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(userMapper::toDT0)
                .toList();
    }


}
