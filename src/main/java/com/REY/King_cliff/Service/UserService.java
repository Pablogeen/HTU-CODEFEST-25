package com.REY.King_cliff.Service;

import com.REY.King_cliff.DTO.ChangePasswordDTO;
import com.REY.King_cliff.DTO.UserLoginDTO;
import com.REY.King_cliff.DTO.UserRequest;
import com.REY.King_cliff.Exception.PasswordIncorrectException;
import com.REY.King_cliff.Exception.PasswordMismatchException;
import com.REY.King_cliff.Exception.UsernameAlreadyExist;
import com.REY.King_cliff.Exception.ValidationException;
import com.REY.King_cliff.Entity.ChangePassword;
import com.REY.King_cliff.Entity.ROLE;
import com.REY.King_cliff.Entity.User;
import com.REY.King_cliff.Repository.ChangePasswordRepo;
import com.REY.King_cliff.Repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.time.LocalDateTime;

@Service
public class UserService implements UserDetailsService {

    private UserRepository repo;
    private AuthenticationManager manager;
    private ChangePasswordRepo changePasswordRepo;
    private JWTService jwtService;

    public UserService(UserRepository repo, AuthenticationManager manager, ChangePasswordRepo changePasswordRepo,JWTService jwtService){
        this.repo= repo;
        this.manager = manager;
        this.changePasswordRepo = changePasswordRepo;
        this.jwtService=jwtService;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repo.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("USERNAME NOT FOUND"));
    }

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public String register(UserRequest request, BindingResult bindingResult, ROLE role) {
        User user = new User();

        if(bindingResult.hasErrors()){
            throw new ValidationException("PLEASE HAVE A VALID INPUT");
        }

        user.setFirstname(request.getFirstname().strip());
        user.setLastname(request.getLastname().strip());

        boolean usernameExist = repo.findByUsername(request.getUsername().strip()).isPresent();

        if(usernameExist){
            throw new UsernameAlreadyExist("USERNAME ALREADY EXIST");
        }
        user.setUsername(request.getUsername().strip());

        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new PasswordMismatchException("PASSWORD MISMATCHED");
        }

        user.setPassword(encoder.encode(request.getPassword()));

        user.setRole(role);

        repo.save(user);

    return "ACCOUNT REGISTERED SUCCESSFULLY";

    }


    public String login(UserLoginDTO loginDTO, BindingResult bindingResult) {

        if(bindingResult.hasErrors()){
            throw new ValidationException("PLEASE MAKE A VALID INPUT");
        }
        Authentication authentication
                = manager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getUsername().strip(), loginDTO.getPassword().strip()));
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(loginDTO.getUsername().strip());
        }else {
            return "INVALID CREDENTIALS";
        }
    }

    @Transactional
    public String changePassword(ChangePasswordDTO changePassword, BindingResult bindingResult) {

        ChangePassword password = new ChangePassword();

        if(bindingResult.hasErrors()){
            throw new ValidationException("PLEASE MAKE A VALID INPUT");
        }

        Authentication authentication
                =SecurityContextHolder.getContext().getAuthentication();

     User user = repo.findByUsername(authentication.getName())
                     .orElseThrow(()->new UsernameNotFoundException("USER NOT FOUND"));


        if(!encoder.matches(changePassword.getOldPassword(), user.getPassword())){
            throw new PasswordIncorrectException("PASSWORD INCORRECT");
        }
        password.setOldPassword(encoder.encode(changePassword.getOldPassword()));

        password.setNewPassword(encoder.encode(changePassword.getNewPassword()));

        password.setUser(user);
        password.setTimestamp(LocalDateTime.now());

       Long id = user.getId();
        changePasswordRepo.save(password);

        repo.changePassword(password.getNewPassword(), id);

        return "PASSWORD CHANGED SUCCESSFULLY";

    }


}
