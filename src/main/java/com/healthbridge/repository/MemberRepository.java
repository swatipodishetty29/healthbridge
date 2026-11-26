package com.healthbridge.repository;
import com.healthbridge.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface MemberRepository extends JpaRepository<Member, Long> { Optional<Member> findByMemberNumber(String memberNumber); }
