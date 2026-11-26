package com.healthbridge.repository;
import com.healthbridge.entity.Deductible;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface DeductibleRepository extends JpaRepository<Deductible, Long> { Optional<Deductible> findByMemberMemberNumber(String memberNumber); }
