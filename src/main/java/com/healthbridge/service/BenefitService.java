package com.healthbridge.service;
import com.healthbridge.dto.BenefitResponse;
import com.healthbridge.entity.MemberCoverage;
import com.healthbridge.exception.ResourceNotFoundException;
import com.healthbridge.repository.BenefitRepository;
import com.healthbridge.repository.MemberCoverageRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
@Service
public class BenefitService {
    private final BenefitRepository benefits; private final MemberCoverageRepository coverages;
    public BenefitService(BenefitRepository benefits, MemberCoverageRepository coverages) { this.benefits = benefits; this.coverages = coverages; }
    public List<BenefitResponse> getMemberBenefits(String memberNumber, int year) {
        LocalDate yearStart = LocalDate.of(year, 1, 1);
        LocalDate yearEnd = LocalDate.of(year, 12, 31);
        MemberCoverage coverage = coverages.findByMemberMemberNumber(memberNumber).stream()
                .filter(c -> "ACTIVE".equalsIgnoreCase(c.getStatus()))
                .filter(c -> !c.getEndDate().isBefore(yearStart) && !c.getEffectiveDate().isAfter(yearEnd))
                .findFirst().orElseThrow(() -> new ResourceNotFoundException("Coverage not found for member: " + memberNumber));
        return benefits.findByPlanId(coverage.getPlan().getId()).stream().map(BenefitResponse::from).toList();
    }
    public List<BenefitResponse> getPlanBenefits(Long planId) { return benefits.findByPlanId(planId).stream().map(BenefitResponse::from).toList(); }
}
