package edu.vinu.loggin.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequestMapping("/api")
@SuppressWarnings("unused")
public class UserController {
    @GetMapping("/users/{id}")
    public String getUser(@PathVariable String id) {
        log.info("Fetching user {}", id);

        if ("0".equals(id)) {
            log.warn("User not found {}", id);
            return "Not Found";
        }

        return "User-" + id;
    }
}
