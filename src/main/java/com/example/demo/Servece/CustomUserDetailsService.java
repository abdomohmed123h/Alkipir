//package com.example.demo.Servece;
//
//import com.example.demo.helper.Custme_UserDetails;
//import com.example.demo.model.Employee;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
////
//   @Autowired
//   private EmployeeService employeeService;
////
//   @Override
//  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//       System.out.println("CustomUserDetailsService loadUserByUsername"+username);
//       Employee employee = employeeService.getEmployeeByUsername(username);
//
//
//       if (employee == null) {
//           throw new UsernameNotFoundException("User not found: " + username);
//       } else {
//           System.out.println("CustomUserDetailsService loadUserByUsername found");
//           System.out.println(employee.getName());
//           System.out.println(employee.getPassword());
//
//       }
////
//        return new Custme_UserDetails(employee);
//    }
//}
//
////
////
