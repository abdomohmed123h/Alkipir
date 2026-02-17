package com.example.demo.Servece;

import com.example.demo.Configuration.JwtTokenHandler;
import com.example.demo.dto.TokenResponse;
import com.example.demo.dto.UserDto;
import com.example.demo.model.Employee;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;
@Service
public class AuthServiceclass implements AuthService {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtTokenHandler jwtTokenHandler;
    @Override
    public TokenResponse login(UserDto userDto)throws RuntimeException {
        Employee employee =employeeService.getEmployeeByUsername(userDto.getUsername());
        if (Objects.isNull(employee)) {
            throw new RuntimeException("auth.user.notfound");
        }
        if (!employee.getPassword().equals(userDto.getPassword())) {
            throw new RuntimeException("auth.password.invalid");
        }
        String token = jwtTokenHandler.createToken(employee);

        return new TokenResponse(token);
    }

    @Override
    public TokenResponse createToken(UserDto userDto) {
        return null;
    }
}
