package com.REY.King_cliff.Controller;

import com.REY.King_cliff.DTO.PaymentRequest;
import com.REY.King_cliff.DTO.StudentDTO;
import com.REY.King_cliff.Entity.Student;
import com.REY.King_cliff.Service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    private StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }

    @GetMapping()
    @PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERVISOR', 'CASHIER')")
    public ResponseEntity<List<Page<Student>>>findAllStudents(@RequestParam(defaultValue = "0")int page, @RequestParam(defaultValue = "10")int size){
        Pageable pageable = PageRequest.of(page, size);
        return new ResponseEntity<>(service.findAllStudents(pageable), HttpStatus.OK);
    }

    @GetMapping("/{id}")
     @PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERVISOR', 'CASHIER')")
    public ResponseEntity<Student> findStudentById(@PathVariable Long id){
        return new ResponseEntity<>(service.findStudentById(id), HttpStatus.OK);
    }

    @PostMapping("/add")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERVISOR')")
    public ResponseEntity<String>addStudent(@RequestBody StudentDTO student){
        return new ResponseEntity<>(service.add(student), HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERVISOR')")
    public ResponseEntity<String> updateStudent(@PathVariable Long id, @RequestBody StudentDTO student){
        return new ResponseEntity<>(service.updateStudent(id,student), HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'SUPERVISOR')")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        return new ResponseEntity<>(service.deleteStudent(id), HttpStatus.OK);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'STUDENT', 'CASHIER', 'SUPERVISOR')")
    public ResponseEntity<List<Student>> searchStudent(@RequestParam String word){
        return new ResponseEntity<>(service.searchStudent(word.strip()), HttpStatus.FOUND);
    }

    @PostMapping("/payment/{index}")
    @PreAuthorize("hasAuthority('CASHIER')")
    public ResponseEntity<String> payDepartmentAmount(@PathVariable String index, @RequestBody PaymentRequest request){
        return new ResponseEntity<>(service.payDepartmentAmount(index, request.getAmount()), HttpStatus.OK);
    }
    
    
}
