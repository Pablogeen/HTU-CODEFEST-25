package com.REY.King_cliff.Controller;

import com.REY.King_cliff.DTO.ChangePasswordDTO;
import com.REY.King_cliff.DTO.UserLoginDTO;
import com.REY.King_cliff.DTO.UserRequest;
import com.REY.King_cliff.Entity.ROLE;
import com.REY.King_cliff.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/codefest")
public class UserController {

    private UserService service;

    public UserController(UserService service){
        this.service = service;
    }

    @PostMapping("/register/student")
        public ResponseEntity<String> registerStudent(@Valid @RequestBody UserRequest request, BindingResult bindingResult){
            String registerStudent = service.register(request,bindingResult, ROLE.STUDENT);
            return new ResponseEntity<>(registerStudent, HttpStatus.CREATED);
        }

    @PostMapping("/register/admin")
        public ResponseEntity<String>registerAdmin(@Valid @RequestBody UserRequest request, BindingResult bindingResult){
            String registerAdmin = service.register(request, bindingResult, ROLE.ADMIN);
            return new ResponseEntity<>(registerAdmin, HttpStatus.CREATED);
        }

    @PostMapping("/register/cashier")
    public ResponseEntity<String>registerCashier(@Valid @RequestBody UserRequest request, BindingResult bindingResult ){
      String registerCashier = service.register(request, bindingResult, ROLE.CASHIER);
        return new ResponseEntity<>(registerCashier, HttpStatus.CREATED);
    }

    @PostMapping("/register/supervisor")
    public ResponseEntity<String>registerSupervisor(@Valid @RequestBody UserRequest request, BindingResult bindingResult){
       String registerSupervisor = service.register(request,bindingResult,ROLE.SUPERVISOR);
        return new ResponseEntity<>(registerSupervisor, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody UserLoginDTO loginDTO, BindingResult bindingResult){
        return new ResponseEntity<>(service.login(loginDTO, bindingResult), HttpStatus.OK);
    }

    @PostMapping("/change-password")
    public ResponseEntity<String>changePassword(@Valid @RequestBody ChangePasswordDTO changePassword, BindingResult bindingResult){
        return new ResponseEntity<>(service.changePassword(changePassword, bindingResult), HttpStatus.OK);
    }
}
