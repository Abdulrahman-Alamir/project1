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

    public softwareengineer_Response createengineer(software_Request request){
        software_engineer entity = new software_engineer();
        entity.setName(request.name());
        entity.setTrack(request.track());

        software_engineer saved = softwareEngineerRepository.save(entity);
        return new softwareengineer_Response(saved.getId(),saved.getName(),saved.getTrack());
    }

    public softwareengineer_Response getEngineerById(Integer id) {
        software_engineer entity = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new softwareengineer_notfound("Engineer not found with id: " + id));

        return new softwareengineer_Response(entity.getId(), entity.getName(), entity.getTrack());

}}
