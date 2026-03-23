package com.weatherjobrecommender.minisaas.controller;

import com.weatherjobrecommender.minisaas.model.request.UserRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public ApiResponse create(@RequestBody UserRequest userRequest) {
        return userService.create(userRequest);
    }

    @GetMapping("/get/{id}")
    public ApiResponse getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @GetMapping("/get-all")
    public ApiResponse getAll() {
        return userService.getAll();
    }

    @PatchMapping("/soft-delete/{id}")
    public ApiResponse softDeleteById(@PathVariable Long id) {
        return userService.softDeleteById(id);
    }

    @DeleteMapping("/hard-delete/{id}")
    public ApiResponse hardDeleteById(@PathVariable Long id) {
        return userService.hardDeleteById(id);
    }

}
