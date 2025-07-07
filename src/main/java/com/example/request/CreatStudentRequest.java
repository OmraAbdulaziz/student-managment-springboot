package com.example.request;

import com.example.entity.Subject;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;


@Data
public class CreatStudentRequest {

    @JsonProperty("first_name")
    @NotBlank(message = "You have to give a first name.")
    private String firstName;

    private String lastName;

    private String email;

    private String street;

    private String city;

    private List<CreateSubjectRequest> subjectsLearnings;
}
