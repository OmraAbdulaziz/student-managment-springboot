package com.example.controller;

import com.example.entity.Address;
import com.example.entity.Student;
import com.example.repository.StudentRepository;
import com.example.request.CreatStudentRequest;
import com.example.request.InQueryRequest;
import com.example.request.UpdateStudentRequest;
import com.example.response.AddressResponse;
import com.example.response.StudentResponse;
import com.example.service.StudentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/student/")
public class StudentController {
                                    // Logs Level : ->
                                    //   Default
                        // Error < Warn < Info < Debug < Trace

    Logger logger = LoggerFactory.getLogger(StudentController.class);

    @Value("${app.name:Defualt Demo App}")
    private String appName;

    @Autowired
    StudentService studentService;

    @Autowired
    StudentRepository studentRepository;


    @GetMapping("getAll")
    public List<StudentResponse> getAllStudent(){

        logger.error("Inside Error");
        logger.warn("Inside Warning");
        logger.info("Inside Info");
        logger.debug("Inside Debug");
        logger.trace("Inside Trace");


        List<Student> studentList = studentService.getAllStudents();
        List<StudentResponse> studentResponseList = new ArrayList<>();

        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });

        return studentResponseList;
    }

    @PostMapping("create")
    public StudentResponse creatStudent(@Valid @RequestBody CreatStudentRequest creatStudentRequest){
        Student student= studentService.createStudent(creatStudentRequest);

        return new StudentResponse(student);
    }

    @PutMapping("update")
    public  StudentResponse updateStudent(@Valid @RequestBody UpdateStudentRequest updateStudentRequest){
    Student student= studentService.UpdateStudent(updateStudentRequest);
    return new StudentResponse(student);
    }

    @PutMapping("updateFirstName/{id}/{firsName}")
    public String updateStudentWithJpql(@PathVariable long id, @PathVariable String firsName){
        return  studentService.updateStudentWithJpql(id,firsName) + " Stdent updated";
    }

//    @DeleteMapping("delete")
//    public String deleteStudent(@RequestParam("id") long id){
//        return studentService.deleteStudent(id);
//    }

    @DeleteMapping("delete/{id}")
    public String deleteStudent(@PathVariable long id){
        return studentService.deleteStudent(id);
    }

    @DeleteMapping("deleteByFirstName/{firstName}")
    public String deleteStudentByFirstName(@PathVariable String firstName){
        return studentService.deleteStudent(firstName) + " student has deleted";
    }

    @GetMapping("getByFirstName/{firstName}")
    public List<StudentResponse> getByFirstName(@PathVariable String firstName){
        List<Student> studentList= studentService.getByFirstName(firstName);
        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });
        return studentResponseList;
    }

    @GetMapping("getByFirstNameAndLastName/{firstName}/{lastName}")
    public StudentResponse getByFirstNameAndLastName(@PathVariable String firstName, @PathVariable String lastName){
        return new StudentResponse(studentService.getByFirstNameAndLastName(firstName, lastName));
    }

    @GetMapping("getByFirstNameOrLastName/{firstName}/{lastName}")
    public List<StudentResponse> getByFirstNameOrLastName(@PathVariable String firstName, @PathVariable String lastName){
        List<Student> studentList= studentService.getByFirstNameOrLastName(firstName, lastName);
        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });
        return studentResponseList;
    }

    @GetMapping("getByFirstNameIn")
    public List<StudentResponse> getByFirstNameIn(@RequestBody InQueryRequest inQueryRequest){

//        logger.info("inQueryRequest = "+ inQueryRequest);

        List<Student> studentList=studentService.getByFirstNameIn(inQueryRequest);
        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });

        logger.info("studentResponseList = "+ studentResponseList);

        return studentResponseList;
    }

    @GetMapping("getWithPagination")
    public List<StudentResponse> getAllStudentWithPagination(@RequestParam int pageNo, @RequestParam int pageSize){
        List<Student> studentList=studentService.getAllStudentsWithPagination(pageNo, pageSize);
        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });
        return studentResponseList;
    }

    @GetMapping("getAllWithSorting")
    public List<StudentResponse> getStudentWithSorting(){
        List<Student> studentList= studentService.getAllWithSorting();
        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });
        return studentResponseList;
    }

    @GetMapping("getLike/{firstName}")
    public List<StudentResponse> getLikeStudent(@PathVariable String firstName){
        List<Student> studentList=studentService.like(firstName);

        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });
        return studentResponseList;
    }

    @GetMapping("getStartWith/{firstName}")
    public List<StudentResponse> getStartWithStudent(@PathVariable String firstName){
        List<Student> studentList=studentService.getStartsWith(firstName);
        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });
        return studentResponseList;
    }

    @GetMapping("getByCity/{city}")
    public List<StudentResponse> getByCity(@PathVariable String city){
        List<Student> studentList=studentService.getByCity(city);

        List<StudentResponse> studentResponseList = new ArrayList<>();
        studentList.stream().forEach(student -> {
            studentResponseList.add(new StudentResponse(student));
        });
        return studentResponseList;
    }

    @GetMapping("getStudentById/{id}")
    public List<AddressResponse> getAddressById(@PathVariable long id){
        List<Address> addressList = studentService.getAddressById(id);
        List<AddressResponse> addressResponseList = new ArrayList<>();
        addressList.stream().forEach(address -> {
            addressResponseList.add(new AddressResponse(address));
        });
        return addressResponseList;
    }
}

