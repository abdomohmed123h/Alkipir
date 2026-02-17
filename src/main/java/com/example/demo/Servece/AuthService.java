package com.example.demo.Servece;

import com.example.demo.dto.TokenResponse;
import com.example.demo.dto.UserDto;

public interface AuthService {
    TokenResponse login(UserDto userDto);
    TokenResponse createToken(UserDto userDto);
}
