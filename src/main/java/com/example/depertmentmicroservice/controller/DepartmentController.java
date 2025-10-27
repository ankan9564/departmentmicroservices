package com.example.depertmentmicroservice.controller;

import com.example.depertmentmicroservice.dto.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private RestTemplate restTemplate;

    private static final String USER_SERVICE_URL = "http://localhost:8083/api/users/";

    @GetMapping("/users/{id}")
    public User getUserFromUserService(@PathVariable Long id) {
        return restTemplate.getForObject(USER_SERVICE_URL + id, User.class);
    }
}
