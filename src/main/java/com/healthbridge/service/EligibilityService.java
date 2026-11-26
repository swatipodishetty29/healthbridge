package com.healthbridge.service;
import com.healthbridge.dto.EligibilityResponse;
import com.healthbridge.entity.MemberCoverage;
import com.healthbridge.exception.ResourceNotFoundException;
import com.healthbridge.repository.MemberCoverageRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
@Service
public class EligibilityService {
    private final MemberCoverageRepository coverages;
    public EligibilityService(MemberCoverageRepository coverages) { this.coverages = coverages; }
    public EligibilityResponse check(String memberNumber, LocalDate date) {
        MemberCoverage c = coverages.findByMemberMemberNumber(memberNumber).stream().filter(x -> x.covers(date)).findFirst().orElse(null);
        if (c == null) return new EligibilityResponse(memberNumber, date, false, "INELIGIBLE", null, null, null);
        return new EligibilityResponse(memberNumber, date, true, "ELIGIBLE", c.getPlan().getPlanName(), c.getEffectiveDate(), c.getEndDate());
    }
}
