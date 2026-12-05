package com.learning.store.demo.dto;

import com.learning.store.demo.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
//    private Long id;

    @NotBlank(message = "User name is required")
    private String name;

    @NotBlank(message = "User email is required")
    @Email(message = "Enter a valid email")
    private String email;

    private Role role;

    @NotBlank(message = "User password should not be blank")
    @Size(min = 6)
    private String password;

    @NotBlank(message = "User should have phone Number")
    @Size(min = 10,max = 10)
    private String phoneNumber;

//    private LocalDateTime createdAt;
}
