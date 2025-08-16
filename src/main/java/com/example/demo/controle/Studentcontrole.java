package com.example.demo.controle;

import com.example.demo.Servece.Studentinterficservese;
import com.example.demo.dto.Studentdto;
import com.example.demo.model.Student;
import jakarta.transaction.SystemException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Studentcontrole {
    @Autowired
    private Studentinterficservese studentinterficservese;
    @PostMapping("/save-student")
    public ResponseEntity<String> save(@RequestBody Student student) throws SystemException {
        try {
            studentinterficservese.saveStudent(student);
            return ResponseEntity.ok("Student saved successfully!");
        } catch (SystemException e) {
            return ResponseEntity.badRequest().body(e.getMessage());

        }}
    @PutMapping("updetstudent")
    public ResponseEntity<String> update(@RequestBody Student student) throws SystemException {
        try {
            studentinterficservese.updateStudent(student);
            return ResponseEntity.ok("Student updated successfully!");

        }catch (SystemException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }}
    @GetMapping("/getstudentbyid")
        public ResponseEntity<?> findStudentByAge(@RequestParam int age){
            try {
                List<Student> students = studentinterficservese.finStudentbyage(age);
                return ResponseEntity.ok(students);
            } catch (SystemException e) {
                return ResponseEntity
                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Error: " + e.getMessage());
            }

        }
    @PostMapping("/savestudentdto")
    public ResponseEntity<String> saveStudentDto(@Valid @RequestBody Studentdto studentdto) throws SystemException {
        studentinterficservese.saveStudto(studentdto);
        return ResponseEntity.ok("Student saved successfully!");
    }





}


