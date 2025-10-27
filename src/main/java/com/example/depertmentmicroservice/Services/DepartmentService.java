package com.example.depertmentmicroservice.Services;

import com.example.depertmentmicroservice.dto.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DepartmentService {

    private final RestTemplate restTemplate;
    private final String userServiceBaseUrl;

    public DepartmentService(RestTemplate restTemplate,
                             @Value("${user.service.base-url}") String userServiceBaseUrl) {
        this.restTemplate = restTemplate;
        this.userServiceBaseUrl = userServiceBaseUrl;
    }

    public User getUserById(Long id) {
        String url = userServiceBaseUrl + "/api/users/" + id;
        return restTemplate.getForObject(url, User.class);
    }
}
