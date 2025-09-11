package com.REY.King_cliff.Repository;

import com.REY.King_cliff.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query(value = "SELECT s FROM Student s WHERE " +
            "lower(s.firstname) LIKE lower(concat('%', :word, '%'))" +
            "OR lower(s.lastname) LIKE lower(concat('%', :word, '%'))" +
            "OR lower(s.indexNumber) LIKE lower(concat('%', :word, '%'))" +
            "OR lower(s.programme) LIKE lower(concat('%', :word, '%'))" +
            "OR lower(s.phone) LIKE lower(concat('%', :word, '%'))" +
            "OR lower(s.position) LIKE lower(concat('%', :word, '%'))" +
            "OR lower(s.year) LIKE lower(concat('%', :word, '%'))")
    Optional<List<Student>> search(String word);

    @Query(value = "SELECT * FROM student WHERE index_number =:indexNumber", nativeQuery = true)
    Optional<Student> findByIndex(String indexNumber);


    @Query(value = "SELECT firstname, lastname, programme, position FROM student where index =:index", nativeQuery = true)
    void getUserDetailsUsingIndex(String index);


    @Modifying
    @Query(value = "UPDATE student SET deus_paid =:amount, payment_date =:timeStamp  WHERE index_number =:index", nativeQuery = true)
    void updateAmount(double amount, String index, LocalDateTime timeStamp);
}
