package com.healthbridge.dto;
import java.time.LocalDate;
public record EligibilityResponse(String memberNumber, LocalDate checkDate, boolean eligible, String status, String planName, LocalDate coverageStart, LocalDate coverageEnd) {}
