package com.india.pollforge.common.status;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @Value("${spring.application.name}")
    private String applicationName ;

    @GetMapping("/api/status")
    public StatusResponse getStatus() {

        String status = "UP" ;
        return new StatusResponse(status, applicationName) ;
    }
}
