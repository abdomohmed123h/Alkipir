package com.example.demo.Configuration.Filter;

import com.example.demo.Configuration.JwtTokenHandler;
import com.example.demo.Servece.EmployeeService;
import com.example.demo.model.Employee;
import com.example.demo.model.Role;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;


@Component
public class AuthFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenHandler jwtTokenHandler;
    @Autowired
    private EmployeeService employeeService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();
        System.out.println("[AuthFilter] Request path: " + path);

        // ignore login endpoints
        if (path.startsWith("/auth")) {
            System.out.println("[AuthFilter] /auth endpoint, skipping JWT check");
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        System.out.println("[AuthFilter] Authorization header: " + authHeader);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("[AuthFilter] Missing or invalid Authorization header");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // extract token
        String token = authHeader.replace("Bearer ", "");
        System.out.println("[AuthFilter] Extracted JWT token: " + token);

        if (!jwtTokenHandler.validateToken(token)) {
            System.out.println("[AuthFilter] JWT token is invalid or expired!");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String userName = jwtTokenHandler.getSubject(token);
        System.out.println("[AuthFilter] Username from token: " + userName);

        Employee employee = employeeService.getEmployeeByUsername(userName);
        if (employee == null) {
            System.out.println("[AuthFilter] No employee found with username: " + userName);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        System.out.println("[AuthFilter] Employee found: " + employee.getName());

        // تحويل الأدوار إلى قائمة SimpleGrantedAuthority
        List<SimpleGrantedAuthority> authorities = employee.getRoles()
                .stream()
                .map(role -> {
                    System.out.println("[AuthFilter] Role found: " + role.getRoleName());
                    return new SimpleGrantedAuthority(role.getRoleName());
                })
                .toList();

        // إنشاء Authentication Token ووضعه في SecurityContext
        var authToken = new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                employee.getName(), null, authorities
        );
        org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(authToken);
        System.out.println("[AuthFilter] Authentication set in SecurityContext with authorities: " + authorities);

        // continue request
        filterChain.doFilter(request, response);
    }



}

