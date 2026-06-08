package com.re.session18.service;



import com.re.session18.model.dto.request.LoginRequest;
import com.re.session18.model.dto.request.UserDTO;
import com.re.session18.model.dto.response.JWTResponse;
import com.re.session18.model.entity.User;

import java.util.List;

public interface UserService {
    User registerUser(UserDTO userDTO);
    JWTResponse login(LoginRequest loginRequest);
    List<User> getAllUsers();
}