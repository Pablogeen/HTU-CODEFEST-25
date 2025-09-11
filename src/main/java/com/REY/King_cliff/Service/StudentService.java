package com.REY.King_cliff.Service;

import com.REY.King_cliff.DTO.EmailValidator;
import com.REY.King_cliff.DTO.StudentDTO;
import com.REY.King_cliff.Entity.Student;
import com.REY.King_cliff.Exception.IndexNumberDoesNotExistException;
import com.REY.King_cliff.Exception.InvalidEmailException;
import com.REY.King_cliff.Exception.StudentNotFoundException;
import com.REY.King_cliff.Repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
public class StudentService {

    private StudentRepository repo;
    private EmailValidator validator;


    public StudentService(StudentRepository repo, EmailValidator validator){
        this.repo = repo;
        this.validator = validator;
    }

    public List<Page<Student>> findAllStudents(Pageable pageable) {
        return Collections.singletonList(repo.findAll(pageable));
    }

    public Student findStudentById(Long id) {
        return repo.findById(id)
                .orElseThrow(()-> new IllegalStateException("STUDENT NOT FOUND"));
    }

    BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String add(StudentDTO student) {
        Student stud = new Student();
        stud.setFirstname(student.getFirstname().strip());
        stud.setLastname(student.getLastname().strip());
        stud.setIndexNumber(student.getIndex().strip());
        stud.setPhone(student.getPhone().strip());
        stud.setProgramme(student.getProgramme().strip());
        boolean validEmail = validator.test(student.getEmail());
        if(!validEmail){
            throw  new InvalidEmailException("INVALID EMAIL");
        }
        stud.setEmail(student.getEmail().strip());
        stud.setPosition(student.getPosition().strip());
        stud.setYear(student.getYear().strip());
        stud.setPassword(passwordEncoder.encode(student.getPassword()));

        repo.save(stud);

        return "STUDENT ADDED SUCCESSFULLY";
    }

    public String updateStudent(Long id,StudentDTO student) {

        Student findExistingStudent =
                repo.findById(id)
                        .orElseThrow(()-> new StudentNotFoundException("STUDENT NOT FOUND"));
        findExistingStudent.setPassword(student.getPassword().strip());
        findExistingStudent.setYear(student.getYear().strip());
        findExistingStudent.setPosition(student.getPosition().strip());
        findExistingStudent.setProgramme(student.getProgramme().strip());
        findExistingStudent.setFirstname(student.getFirstname().strip());
        findExistingStudent.setLastname(student.getLastname().strip());
        findExistingStudent.setIndexNumber(student.getIndex().strip());
        findExistingStudent.setEmail(student.getEmail().strip());
        findExistingStudent.setPassword(passwordEncoder.encode(student.getPassword()));

        repo.save(findExistingStudent);

        return "UPDATED SUCCESSFULLY";
    }
    public String deleteStudent(Long id){
        repo.deleteById(id);

        return "DELETED SUCCESSFULLY";
    }


    public List<Student> searchStudent(String word) {
        return repo.search(word.strip())
                .orElseThrow(()-> new StudentNotFoundException("STUDENT NOT FOUND"));
    }


    @Transactional
    public String payDepartmentAmount(String index, double amount) {

        boolean IndexNumberExit = repo.findByIndex(index.strip()).isPresent();

        if(!IndexNumberExit){
            throw new IndexNumberDoesNotExistException("INDEX NUMBER NOT FOUND");
        }
       // repo.getUserDetailsUsingIndex(index.strip());

        LocalDateTime timeStamp = LocalDateTime.now();

        repo.updateAmount(amount, index, timeStamp);

        return "PAYMENT MADE SUCCESSFULLY";
    }
}
