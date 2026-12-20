package com.abdo.springboot.springboot;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@RestController
@RequestMapping("api/v1/software_engineer")
public class software_engineer_Controler {
    private final software_engineerService software_engineerService;

    public software_engineer_Controler(software_engineerService software_engineerService) {
        this.software_engineerService = software_engineerService;
    }

    @GetMapping
    public List<software_engineer> getengineer() {

     return software_engineerService.getAllsoftwareEngineers();
}


    @PostMapping
    public ResponseEntity<softwareengineer_Response> createEngineer(@Valid @RequestBody software_Request request) {
        softwareengineer_Response created = software_engineerService.createengineer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @GetMapping("/{id}")
    public ResponseEntity<softwareengineer_Response> getEngineerById(@PathVariable Integer id) {
        return ResponseEntity.ok(software_engineerService.getEngineerById(id));
    }
}
