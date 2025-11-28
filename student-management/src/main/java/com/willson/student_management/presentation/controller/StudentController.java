package com.willson.student_management.presentation.controller;

import com.willson.student_management.application.DeleteStudentService;
import com.willson.student_management.application.GetAllStudentService;
import com.willson.student_management.application.GetByIdStudentService;
import com.willson.student_management.application.SaveStudentService;
import com.willson.student_management.domain.model.Student;
import com.willson.student_management.presentation.dto.SaveStudentRequest;
import com.willson.student_management.presentation.dto.StudentResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final GetAllStudentService getAS;
    private final DeleteStudentService delS;
    private final SaveStudentService saveS;
    private final GetByIdStudentService getS;

    public StudentController(GetAllStudentService getAS, DeleteStudentService delS, SaveStudentService saveS, GetByIdStudentService getS) {
        this.getAS = getAS;
        this.delS = delS;
        this.saveS = saveS;
        this.getS = getS;
    }

    @GetMapping
    public List<StudentResponse> getAll(){
        return getAS.execute().stream().map(StudentResponse::new).toList();
    }

    @GetMapping("/{id}")
    public StudentResponse get(@PathVariable UUID id){
        return new StudentResponse(getS.execute(id));
    }

    @PostMapping
    public StudentResponse create(@RequestBody @Valid SaveStudentRequest r){
        Student s = new Student(r.getNIM(), r.getNamaDepan(), r.getNamaBelakang(), r.getTanggalLahir());
        return new StudentResponse(saveS.execute(s));
    }

    @PutMapping("/{id}")
    public StudentResponse update(@RequestBody @Valid SaveStudentRequest r, @PathVariable UUID id){
        Student s = new Student(id, r.getNIM(), r.getNamaDepan(), r.getNamaBelakang(), r.getTanggalLahir());
        return new StudentResponse(saveS.execute(s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        boolean success = delS.execute(id);
        if (success) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
