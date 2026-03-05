package com.example.demo.repo;

import com.example.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface Employeerepo extends JpaRepository<Employee, Long> {

    Employee findByName(String name);

    @Query("""
    SELECT e FROM Employee e
    LEFT JOIN FETCH e.roles
    WHERE e.name = :name
""")
    Employee findByNameWithRoles(@Param("name") String name);
}