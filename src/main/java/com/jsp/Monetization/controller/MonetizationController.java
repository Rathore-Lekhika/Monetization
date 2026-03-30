package com.jsp.Monetization.controller;

import com.jsp.Monetization.dto.AppResponseDTO;
import com.jsp.Monetization.service.MonetizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

public class MonetizationController {
    @Autowired
    private MonetizationService monetizationService;

    @PostMapping("/allocateMonetization")
    public AppResponseDTO processAllocateMonetization(@RequestBody Map<String,Object> plan) {
        return monetizationService.processAllocateMonetization(plan);
    }
}

