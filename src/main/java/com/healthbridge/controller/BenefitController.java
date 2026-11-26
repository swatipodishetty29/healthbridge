package com.healthbridge.controller;
import com.healthbridge.dto.BenefitResponse;
import com.healthbridge.service.BenefitService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1")
public class BenefitController {
    private final BenefitService service;
    public BenefitController(BenefitService service) { this.service = service; }
    @GetMapping("/members/{memberNumber}/benefits") public List<BenefitResponse> memberBenefits(@PathVariable String memberNumber, @RequestParam(defaultValue="2026") int year) { return service.getMemberBenefits(memberNumber, year); }
    @GetMapping("/plans/{planId}/benefits") public List<BenefitResponse> planBenefits(@PathVariable Long planId) { return service.getPlanBenefits(planId); }
}
