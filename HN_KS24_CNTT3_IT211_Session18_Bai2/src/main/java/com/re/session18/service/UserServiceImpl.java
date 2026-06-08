package com.re.session18.service;

import com.re.session18.model.dto.request.LoginRequest;
import com.re.session18.model.dto.request.UserDTO;
import com.re.session18.model.dto.response.JWTResponse;
import com.re.session18.model.entity.User;
import com.re.session18.repository.UserRepository;
import com.re.session18.security.jwt.JWTProvider;
import com.re.session18.security.pricical.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWTProvider jwtProvider;

    @Override
    public User registerUser(UserDTO userDTO) {

        User user = User.builder()
                .username(userDTO.getEmail())
                .password(passwordEncoder.encode(userDTO.getPassword()))
                .email(userDTO.getEmail())
                .phone(userDTO.getPhone())
                .roles(userDTO.getRoles())
                .build();

        return userRepository.save(user);
    }

    @Override
    public JWTResponse login(LoginRequest loginRequest) {

        try{
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            String token = jwtProvider.generateToken(userDetails.getUsername());

            return JWTResponse.builder()
                    .username(userDetails.getUsername())
                    .fullName(userDetails.getFullName())
                    .enabled(userDetails.getEnabled())
                    .authorities(userDetails.getAuthorities())
                    .token(token)
                    .build();
        } catch (AuthenticationException e) {
            log.info("Sai email hoặc password ",e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
