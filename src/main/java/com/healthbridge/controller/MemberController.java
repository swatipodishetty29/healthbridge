package com.healthbridge.controller;
import com.healthbridge.dto.MemberResponse;
import com.healthbridge.service.MemberService;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/members")
public class MemberController {
    private final MemberService service;
    public MemberController(MemberService service) { this.service = service; }
    @GetMapping("/{memberNumber}") public MemberResponse getMember(@PathVariable String memberNumber) { return service.getMember(memberNumber); }
}
