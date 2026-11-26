package com.healthbridge.dto;
import java.math.BigDecimal;
public record DeductibleResponse(String memberNumber, BigDecimal totalAmount, BigDecimal amountUsed, BigDecimal remainingAmount) {}
