package com.weatherjobrecommender.minisaas.controller;

import com.weatherjobrecommender.minisaas.model.request.BusinessRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.service.BusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/businesses")
@RequiredArgsConstructor
public class BusinessController {

    private final BusinessService businessService;


    @PostMapping("/create")
    public ApiResponse create(@RequestBody BusinessRequest businessRequest) {
        return businessService.create(businessRequest);
    }

    @GetMapping("/get/{id}")
    public ApiResponse getById(@PathVariable Long id) {
        return businessService.getById(id);
    }

    @GetMapping("/all")
    public ApiResponse getAll() {
        return businessService.getAll();
    }

    @PatchMapping("/soft-delete/{id}")
    public ApiResponse softDeleteById(@PathVariable Long id) {
        return businessService.softDeleteById(id);
    }


    @DeleteMapping("/hard-delete/{id}")
    public ApiResponse harDeleteById(@PathVariable Long id) {
        return businessService.hardDeleteById(id);
    }
}
