package com.example.demo.repo;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Sudentrepo  extends JpaRepository<Student,Integer> {
    @Override
    boolean  existsById(Integer integer);
    @Query("SELECT s FROM Student s WHERE s.age = :age")
    List<Student> findByAge(@Param("age") int age);
    // 8643148

}
