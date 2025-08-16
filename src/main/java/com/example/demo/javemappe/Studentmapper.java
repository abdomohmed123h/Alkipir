package com.example.demo.javemappe;

import com.example.demo.dto.Studentdto;
import com.example.demo.model.Student;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring") // ✅ Tell MapStruct to generate a Spring bean
public interface Studentmapper {
    Studentdto todto(Student student);
    Student toEntity(Studentdto studentdto);
    List<Studentdto> todto(List<Student> students);
    List<Student> toentity(List<Studentdto> studentdtos);
}
