package com.springboot.spring_intro.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @Schema(description = "User email address", example = "admin@gmail.com")
    private String email;

    @Schema(description = "User password", example = "admin@100")
    private String password;
}
