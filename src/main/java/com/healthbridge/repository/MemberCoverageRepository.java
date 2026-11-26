package com.healthbridge.repository;
import com.healthbridge.entity.MemberCoverage;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MemberCoverageRepository extends JpaRepository<MemberCoverage, Long> { List<MemberCoverage> findByMemberMemberNumber(String memberNumber); }
