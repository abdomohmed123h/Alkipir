package com.example.demo.Servece;

import com.example.demo.dto.Studentdto;

import com.example.demo.javemappe.Studentmapper;
import com.example.demo.model.Student;
import com.example.demo.repo.Sudentrepo;

import jakarta.transaction.SystemException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class studentswrvece implements Studentinterficservese {
    @Autowired
    private Sudentrepo studentrepo;
//    @Autowired
    ////    private ModelMapper modelMapper;
    @Autowired
    private Studentmapper studentmapper;


    @Override
    public void saveStudent(Student student) throws SystemException {
        if (null != student.getId()) {
            throw new SystemException("Student id must be null");
        } else {
            studentrepo.save(student);
        }
    }

    @Override
    public void updateStudent(Student student) throws SystemException {
        if (null == student.getId()) {
            throw new SystemException("Student id must be not null");
        } else if (studentrepo.existsById(student.getId())) {
            studentrepo.save(student);

        } else {
            throw new SystemException("Student id not exist");
        }

    }

    @Override
    public List<Student> finStudentbyage(int age) throws SystemException {
        if (age < 0 || age > 90) {
            throw new SystemException("Age must be between 0 and 90");
        } else {
            return studentrepo.findByAge(age);
        }
    }

    public void saveStudto(Studentdto studentdto) throws SystemException {
        Student student = studentmapper.toEntity(studentdto);
        studentrepo.save(student);
    }


    }








