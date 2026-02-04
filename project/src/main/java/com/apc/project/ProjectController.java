package com.apc.project;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProjectController {

    @GetMapping("/project/hello")
    public String helloProject() {
        return "Hello from Project Service!";
    }
}
