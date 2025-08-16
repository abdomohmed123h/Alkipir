package com.example.demo.Servece;

import com.example.demo.dto.Studentdto;

import com.example.demo.model.Student;
import jakarta.transaction.SystemException;

import java.util.List;

public interface Studentinterficservese {
    void saveStudent(Student student) throws SystemException;
    void updateStudent(Student student) throws SystemException;
    List<Student> finStudentbyage(int age) throws SystemException;
     void saveStudto(Studentdto studentdto) throws SystemException;


}
