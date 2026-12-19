package com.abdo.springboot.springboot;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class software_engineerService {

    private final software_engineerRepository softwareEngineerRepository;

    public software_engineerService(
            software_engineerRepository softwareEngineerRepository)
    {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<software_engineer> getAllsoftwareEngineers(){
        return softwareEngineerRepository.findAll();
    }


}
