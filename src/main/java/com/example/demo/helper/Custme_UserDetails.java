//package com.example.demo.helper;
//
//import com.example.demo.model.Employee;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//import java.util.Collections;
//
//public class Custme_UserDetails implements UserDetails {
//
//    private final Employee employee;
//
//    public Custme_UserDetails(Employee employee) {   // <-- PUBLIC HERE
//        this.employee = employee;
//    }
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return employee.getRoles().stream()
//                .map(role -> (GrantedAuthority) () -> role.getRoleName())
//                .toList();
//    }
//
//    @Override
//    public String getPassword() {
//        return employee.getPassword();
//    }
//
//    @Override
//    public String getUsername() {
//        return employee.getName();
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        return true;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        return true;
//    }
//}
