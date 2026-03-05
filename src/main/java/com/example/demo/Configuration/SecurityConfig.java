package com.example.demo.Configuration;

import com.example.demo.Configuration.Filter.AuthFilter;
import com.example.demo.Servece.CustumAuthptoide;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustumAuthptoide customAuthProvider;
    @Autowired
    private AuthFilter authFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())

                // 🔥 Added: Your Custom Authentication Provider
                .authenticationProvider(customAuthProvider)

                // ✅ From Photo: Stateless Session (Best for APIs)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // ✅ From Photo: Specific URL Permissions
                .authorizeHttpRequests(api -> api
                        // 1. /student -> ADMIN or MANGER
                        .requestMatchers(HttpMethod.GET, "/student").hasAnyRole("ADMIN", "MANGER")

                        // 2. /student/get-student-by-name -> USER
                        .requestMatchers(HttpMethod.GET, "/student/get-student-by-name").hasRole("USER")

                        // 3. /student/getStudent/** -> ADMIN
                        .requestMatchers(HttpMethod.GET, "/student/getStudent/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/save-student").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/save-student").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/auth/**").permitAll()

                        // 4. Any other request needs login
                        .anyRequest().authenticated()
                );

        // ✅ From Photo: Basic Auth
//                .httpBasic(Customizer.withDefaults());
        http.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}