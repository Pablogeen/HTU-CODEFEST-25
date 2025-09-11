package com.REY.King_cliff.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<?> usernameNotFoundException(UsernameNotFoundException e, WebRequest request){
        ErrorDetails errorDetails = new ErrorDetails(
                "USERNAME NOT FOUND",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UsernameAlreadyExist.class)
    public ResponseEntity<?> usernameAlreadyExist(UsernameAlreadyExist e, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                "USERNAME ALREADY EXIST",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);

    }
    @ExceptionHandler(PasswordIncorrectException.class)
    public ResponseEntity<?> passwordIncorrect(PasswordIncorrectException e, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                "PASSWORD INCORRECT",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);

    }

    @ExceptionHandler(GenericException.class)
    public ResponseEntity<?> genericException(GenericException e, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                "INTERNAL SERVER ERROR",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);

    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> validationException(ValidationException e, WebRequest request) {
        ErrorDetails errorDetails = new ErrorDetails(
                "PLEASE MAKE A CORRECT INPUT",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(IndexNumberDoesNotExistException.class)
    public ResponseEntity<?> indexNumberException(IndexNumberDoesNotExistException e, WebRequest request){
        ErrorDetails details = new ErrorDetails(
                "INDEX NUMBER NOT FOUND",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidEmailException.class)
    public ResponseEntity<?> invalidEmailException(InvalidEmailException e, WebRequest request) {
        ErrorDetails details = new ErrorDetails(
                "INVALID EMAIL",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<?> studentNotFoundException(StudentNotFoundException e, WebRequest request) {
        ErrorDetails details = new ErrorDetails(
                "STUDENT NOT FOUND",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()

        );
        return new ResponseEntity<>(details, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(PasswordMismatchException.class)
    public ResponseEntity<?> passwordMismatchException(PasswordMismatchException e, WebRequest request) {
        ErrorDetails details = new ErrorDetails(
                "PASSWORD MISMATCH",
                e.getMessage(),
                request.getDescription(false),
                LocalDateTime.now()

        );
        return new ResponseEntity<>(details, HttpStatus.CONFLICT);

    }
}
