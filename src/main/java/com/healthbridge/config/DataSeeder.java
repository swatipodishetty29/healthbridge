package com.healthbridge.config;
import com.healthbridge.entity.*;
import com.healthbridge.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.time.LocalDate;
@Configuration
public class DataSeeder {
    @Bean CommandLineRunner seed(MemberRepository members, PlanRepository plans, MemberCoverageRepository coverages, BenefitRepository benefits, DeductibleRepository deductibles) {
        return args -> {
            if (members.count() > 0) return;
            Member m = members.save(new Member("Alex", "Morgan", "HB10001", LocalDate.of(1995, 4, 12)));
            Plan p = plans.save(new Plan("Silver Plus", "PPO"));
            coverages.save(new MemberCoverage(m, p, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31), "ACTIVE"));
            benefits.save(new Benefit(p, "PRIMARY_CARE", new BigDecimal("80.00"), new BigDecimal("25.00")));
            benefits.save(new Benefit(p, "SPECIALIST", new BigDecimal("70.00"), new BigDecimal("40.00")));
            benefits.save(new Benefit(p, "EMERGENCY", new BigDecimal("90.00"), new BigDecimal("100.00")));
            deductibles.save(new Deductible(m, new BigDecimal("1500.00"), new BigDecimal("450.00")));
        };
    }
}
