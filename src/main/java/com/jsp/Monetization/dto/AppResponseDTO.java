package com.jsp.Monetization.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AppResponseDTO {
    private String statusCode;
    private String statusMessage;
    private String errorMessage;
    private Object data;
}
