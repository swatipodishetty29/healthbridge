package com.healthbridge.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "members")
public class Member {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String firstName;
    @Column(nullable = false) private String lastName;
    @Column(nullable = false, unique = true) private String memberNumber;
    private LocalDate dateOfBirth;

    protected Member() {}
    public Member(String firstName, String lastName, String memberNumber, LocalDate dateOfBirth) {
        this.firstName = firstName; this.lastName = lastName;
        this.memberNumber = memberNumber; this.dateOfBirth = dateOfBirth;
    }
    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getMemberNumber() { return memberNumber; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
}
