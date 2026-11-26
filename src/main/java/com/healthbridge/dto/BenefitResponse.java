package com.healthbridge.dto;
import com.healthbridge.entity.Benefit;
import java.math.BigDecimal;
public record BenefitResponse(Long benefitId, Long planId, String planName, String serviceType, BigDecimal coveragePercentage, BigDecimal copayAmount) {
    public static BenefitResponse from(Benefit b) { return new BenefitResponse(b.getId(), b.getPlan().getId(), b.getPlan().getPlanName(), b.getServiceType(), b.getCoveragePercentage(), b.getCopayAmount()); }
}
