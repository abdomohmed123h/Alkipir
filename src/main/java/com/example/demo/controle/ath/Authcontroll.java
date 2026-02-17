package com.example.demo.controle.ath;

import com.example.demo.Servece.AuthService;
import com.example.demo.dto.TokenResponse;
import com.example.demo.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class Authcontroll {
    @Autowired

    private AuthService authService;
    @PostMapping("login")
    ResponseEntity<TokenResponse> login(@RequestBody UserDto userDto) {
          ;
        TokenResponse tokenResponse = new TokenResponse("مننىننىنىةىةى ةىىنن");
        return ResponseEntity.ok(authService.login(userDto));
    }

}
