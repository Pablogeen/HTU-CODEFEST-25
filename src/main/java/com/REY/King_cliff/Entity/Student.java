package com.REY.King_cliff.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore
    private Long id;
    private String firstname;
    private String lastname;
    private String indexNumber;
    private String programme;
    private String phone;
    private String position;
    private String year;
    private String email;
    private double deusPaid=0.00;
    private LocalDateTime paymentDate;
    @JsonIgnore
    private String password;



}

