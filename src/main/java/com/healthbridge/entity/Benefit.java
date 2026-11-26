package com.healthbridge.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "benefits")
public class Benefit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "plan_id") private Plan plan;
    @Column(nullable = false) private String serviceType;
    private BigDecimal coveragePercentage;
    private BigDecimal copayAmount;

    protected Benefit() {}
    public Benefit(Plan plan, String serviceType, BigDecimal coveragePercentage, BigDecimal copayAmount) {
        this.plan = plan; this.serviceType = serviceType; this.coveragePercentage = coveragePercentage; this.copayAmount = copayAmount;
    }
    public Long getId() { return id; }
    public Plan getPlan() { return plan; }
    public String getServiceType() { return serviceType; }
    public BigDecimal getCoveragePercentage() { return coveragePercentage; }
    public BigDecimal getCopayAmount() { return copayAmount; }
}
