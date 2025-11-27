package com.example.demo.Servece;

import com.example.demo.model.Employee;
import com.example.demo.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;


@Service
public class CustumAuthptoide implements AuthenticationProvider {

    @Autowired
    private EmployeeService employeeService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {

        // 1) Read username
        String username = authentication.getName();

        // 2) Read raw password entered by user
        String rawPassword = authentication.getCredentials().toString();

        // 3) Fetch employee from DB
        Employee employee = employeeService.getEmployeeByUsername(username);

        if (employee == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }

        System.out.println("User found: " + employee.getName());
        System.out.println("DB Password: " + employee.getPassword());
        System.out.println("Entered Password: " + rawPassword);

        // 4) Compare passwords
        if (!employee.getPassword().equals(rawPassword)) {
            throw new BadCredentialsException("Incorrect password");
        }

        // 5) Load roles
        Collection<SimpleGrantedAuthority> authorities = new ArrayList<>();

        for (Role role : employee.getRoles()) {
            authorities.add(new SimpleGrantedAuthority(  role.getRoleName()));
        }

        // 6) Return authenticated token
        return new UsernamePasswordAuthenticationToken(username, rawPassword, authorities);
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }
}
