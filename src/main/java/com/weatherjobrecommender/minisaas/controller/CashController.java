package com.weatherjobrecommender.minisaas.controller;


import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.service.CashService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/cash")
@RequiredArgsConstructor
public class CashController {

    private final CashService cashService;

    @GetMapping("/today/{businessId}")
    public ApiResponse todayCash(@PathVariable Long businessId) {
        return cashService.todayCash(businessId);
    }

    @GetMapping("/between/{businessId}")
    public ApiResponse cashBetween(@RequestParam Long businessId,
                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return cashService.cashBetween(from, to, businessId);
    }
}
