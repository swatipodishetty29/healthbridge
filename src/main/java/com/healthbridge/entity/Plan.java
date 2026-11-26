package com.healthbridge.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "plans")
public class Plan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String planName;
    @Column(nullable = false) private String planType;

    protected Plan() {}
    public Plan(String planName, String planType) { this.planName = planName; this.planType = planType; }
    public Long getId() { return id; }
    public String getPlanName() { return planName; }
    public String getPlanType() { return planType; }
}
