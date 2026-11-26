package com.healthbridge.controller;
import com.healthbridge.dto.EligibilityResponse;
import com.healthbridge.service.EligibilityService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
@RestController @RequestMapping("/api/v1/members")
public class EligibilityController {
    private final EligibilityService service;
    public EligibilityController(EligibilityService service) { this.service = service; }
    @GetMapping("/{memberNumber}/eligibility") public EligibilityResponse check(@PathVariable String memberNumber, @RequestParam LocalDate date) { return service.check(memberNumber, date); }
}
