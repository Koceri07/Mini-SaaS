package com.weatherjobrecommender.minisaas.controller;


import com.weatherjobrecommender.minisaas.model.request.CustomerRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/create")
    public ApiResponse create(@RequestBody CustomerRequest customerRequest) {
        return customerService.create(customerRequest);
    }

    @GetMapping("/get/{id}")
    public ApiResponse getById(@PathVariable Long id) {
        return customerService.getById(id);
    }

    @GetMapping("/get-all")
    public ApiResponse getAll() {
        return customerService.getAll();
    }

    @PatchMapping("/soft-delete/{id}")
    public ApiResponse softDeleteById(@PathVariable Long id) {
        return customerService.softDeleteById(id);
    }

    @DeleteMapping("/hard-delete/{id}")
    public ApiResponse hardDeleteById(@PathVariable Long id) {
        return customerService.hardDeleteById(id);
    }


}
