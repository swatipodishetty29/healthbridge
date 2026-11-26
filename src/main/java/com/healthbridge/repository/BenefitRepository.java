package com.healthbridge.repository;
import com.healthbridge.entity.Benefit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface BenefitRepository extends JpaRepository<Benefit, Long> { List<Benefit> findByPlanId(Long planId); }
