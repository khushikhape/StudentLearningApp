package com.project.StudentLearningApp.controller;

import com.project.StudentLearningApp.dto.TestDto;
import com.project.StudentLearningApp.dto.UserTestResultDto;
import com.project.StudentLearningApp.entity.Test;
import com.project.StudentLearningApp.repository.UserTestResultRepo;
import com.project.StudentLearningApp.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
@PreAuthorize("hasAuthority('ADMIN')")
public class AdminTestController {
    @Autowired
    private TestService service;


    @Autowired
    private UserTestResultRepo userTestResultRepo;





    @PostMapping("/test/add")
    public ResponseEntity<Test> addTest(@RequestBody TestDto testDto)
    {
        return ResponseEntity.ok(service.addTest(testDto));
    }


    @DeleteMapping("/test/delete/{id}")
    public ResponseEntity<String> deleteTest(@PathVariable Long id)
    {
        service.deleteTest(id);

        return ResponseEntity.ok("Test Deleted Successful!");
    }




    @GetMapping("test/getResult")
    public ResponseEntity<List<UserTestResultDto>>  getAllResult()
    {
        return ResponseEntity.ok(service.getAllResults());
    }

}
