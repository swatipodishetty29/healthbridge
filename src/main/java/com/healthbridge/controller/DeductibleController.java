package com.healthbridge.controller;
import com.healthbridge.dto.DeductibleResponse;
import com.healthbridge.service.DeductibleService;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/members")
public class DeductibleController {
    private final DeductibleService service;
    public DeductibleController(DeductibleService service) { this.service = service; }
    @GetMapping("/{memberNumber}/deductible") public DeductibleResponse get(@PathVariable String memberNumber) { return service.get(memberNumber); }
}
