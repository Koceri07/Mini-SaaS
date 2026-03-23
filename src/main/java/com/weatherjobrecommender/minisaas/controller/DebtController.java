package com.weatherjobrecommender.minisaas.controller;

import com.weatherjobrecommender.minisaas.model.request.DebtRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.service.DebtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/debts")
@RequiredArgsConstructor
public class DebtController {

    private final DebtService debtService;

    @PostMapping("/create")
    public ApiResponse create(@RequestBody DebtRequest debtRequest) {
        return debtService.create(debtRequest);
    }

    @GetMapping("/get/{id}")
    public ApiResponse getById(@PathVariable Long id) {
        return debtService.getById(id);
    }

    @GetMapping("/get-all")
    public ApiResponse getAll() {
        return debtService.getAll();
    }

    @PatchMapping("/soft-delete/{id}")
    public ApiResponse softDeleteById(@PathVariable Long id) {
        return debtService.softDeleteById(id);
    }

    @DeleteMapping("/hard-delete/{id}")
    public ApiResponse hardDeleteById(@PathVariable Long id) {
        return debtService.hardDeleteById(id);
    }

    @GetMapping("/overdue/{businessId}")
    public ApiResponse getOverdueDebts(@PathVariable Long businessId
                                        ) {
        return debtService.getOverdueDebts(businessId);
    }
}
