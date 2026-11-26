package com.healthbridge.service;
import com.healthbridge.dto.MemberResponse;
import com.healthbridge.entity.Member;
import com.healthbridge.exception.ResourceNotFoundException;
import com.healthbridge.repository.MemberRepository;
import org.springframework.stereotype.Service;
@Service
public class MemberService {
    private final MemberRepository members;
    public MemberService(MemberRepository members) { this.members = members; }
    public MemberResponse getMember(String memberNumber) { return MemberResponse.from(findMember(memberNumber)); }
    public Member findMember(String memberNumber) { return members.findByMemberNumber(memberNumber).orElseThrow(() -> new ResourceNotFoundException("Member not found: " + memberNumber)); }
}
