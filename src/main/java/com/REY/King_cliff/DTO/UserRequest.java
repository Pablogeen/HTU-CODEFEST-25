package com.REY.King_cliff.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {

    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String firstname;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String lastname;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    private String username;
    @NotBlank(message = "Field must not be blank")
    @NotNull(message = "Field must not be null")
    @Size(min = 5, max=100, message = "Password Not Strong")
    private String password;
    @Size(min = 5, max=100, message = "Password Not Strong")
    private String confirmPassword;
}
