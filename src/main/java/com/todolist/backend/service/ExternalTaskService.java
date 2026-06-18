package com.todolist.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalTaskService {

    private final RestTemplate restTemplate = new RestTemplate();

    public Object[] getExternalTasks() {
        return restTemplate.getForObject(
                "https://jsonplaceholder.typicode.com/todos",
                Object[].class
        );
    }
}