package com.example.request;

import com.example.entity.Student;
import lombok.Data;

import java.util.List;

@Data
public class InQueryRequest {
    List<String> firstNames;
}
