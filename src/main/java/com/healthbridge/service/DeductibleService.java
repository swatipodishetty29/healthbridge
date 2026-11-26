package com.healthbridge.service;
import com.healthbridge.dto.DeductibleResponse;
import com.healthbridge.entity.Deductible;
import com.healthbridge.exception.ResourceNotFoundException;
import com.healthbridge.repository.DeductibleRepository;
import org.springframework.stereotype.Service;
@Service
public class DeductibleService {
    private final DeductibleRepository repo;
    public DeductibleService(DeductibleRepository repo) { this.repo = repo; }
    public DeductibleResponse get(String memberNumber) {
        Deductible d = repo.findByMemberMemberNumber(memberNumber).orElseThrow(() -> new ResourceNotFoundException("Deductible record not found for member: " + memberNumber));
        return new DeductibleResponse(memberNumber, d.getTotalAmount(), d.getAmountUsed(), d.getRemaining());
    }
}
