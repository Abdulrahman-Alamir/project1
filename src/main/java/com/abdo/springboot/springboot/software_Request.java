package com.abdo.springboot.springboot;

import jakarta.validation.constraints.NotBlank;

public record software_Request
    (
            @NotBlank(message = "name is required") String name,
    @NotBlank(message = "track name is required") String track
            )
{}
