package com.healthbridge.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "deductibles")
public class Deductible {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) @JoinColumn(name = "member_id") private Member member;
    @Column(nullable = false) private BigDecimal totalAmount;
    @Column(nullable = false) private BigDecimal amountUsed;

    protected Deductible() {}
    public Deductible(Member member, BigDecimal totalAmount, BigDecimal amountUsed) { this.member = member; this.totalAmount = totalAmount; this.amountUsed = amountUsed; }
    public Long getId() { return id; }
    public Member getMember() { return member; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public BigDecimal getAmountUsed() { return amountUsed; }
    public BigDecimal getRemaining() { return totalAmount.subtract(amountUsed).max(BigDecimal.ZERO); }
}
