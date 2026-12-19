package com.abdo.springboot.springboot;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
