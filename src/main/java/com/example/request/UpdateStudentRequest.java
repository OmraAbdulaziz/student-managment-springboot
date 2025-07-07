package com.example.request;


import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UpdateStudentRequest {

    @NotNull(message = "id is requaired")
    private long id;

    private String firstName;

    private String lastName;

    private String email;
}
