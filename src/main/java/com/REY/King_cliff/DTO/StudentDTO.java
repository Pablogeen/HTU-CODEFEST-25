package com.REY.King_cliff.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;



@Data
public class StudentDTO {
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String firstname;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String lastname;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String index;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String programme;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String phone;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String position;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String year;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String email;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String password;
}
