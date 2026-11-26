package com.healthbridge.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "member_coverages")
public class MemberCoverage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "member_id") private Member member;
    @ManyToOne(optional = false) @JoinColumn(name = "plan_id") private Plan plan;
    @Column(nullable = false) private LocalDate effectiveDate;
    @Column(nullable = false) private LocalDate endDate;
    @Column(nullable = false) private String status;

    protected MemberCoverage() {}
    public MemberCoverage(Member member, Plan plan, LocalDate effectiveDate, LocalDate endDate, String status) {
        this.member = member; this.plan = plan; this.effectiveDate = effectiveDate; this.endDate = endDate; this.status = status;
    }
    public Long getId() { return id; }
    public Member getMember() { return member; }
    public Plan getPlan() { return plan; }
    public LocalDate getEffectiveDate() { return effectiveDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getStatus() { return status; }
    public boolean covers(LocalDate date) { return !date.isBefore(effectiveDate) && !date.isAfter(endDate) && "ACTIVE".equalsIgnoreCase(status); }
}
