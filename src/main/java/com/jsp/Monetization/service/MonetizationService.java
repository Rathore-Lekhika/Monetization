package com.jsp.Monetization.service;

import com.jsp.Monetization.dto.AppResponseDTO;

import java.util.Map;

public interface MonetizationService {
    AppResponseDTO processAllocateMonetization(Map<String,Object> plan);
}
