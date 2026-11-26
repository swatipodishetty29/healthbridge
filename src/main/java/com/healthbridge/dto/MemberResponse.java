package com.healthbridge.dto;
import com.healthbridge.entity.Member;
import java.time.LocalDate;
public record MemberResponse(Long id, String memberNumber, String firstName, String lastName, LocalDate dateOfBirth) {
    public static MemberResponse from(Member m) { return new MemberResponse(m.getId(), m.getMemberNumber(), m.getFirstName(), m.getLastName(), m.getDateOfBirth()); }
}
