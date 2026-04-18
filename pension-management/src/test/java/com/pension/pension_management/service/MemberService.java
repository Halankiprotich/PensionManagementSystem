package com.pension.pension_management.service;


import com.pension.pension_management.dto.MemberResponse;
import com.pension.pension_management.entity.Member;
import com.pension.pension_management.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberResponse createMember(Member member) {
        Member saved = memberRepository.save(member);
        return convertToResponse(saved);
    }

    public MemberResponse getMember(String memberNumber) {
        Member member = memberRepository.findByMemberNumber(memberNumber)
                .orElseThrow(() -> new RuntimeException("Member not found"));
        return convertToResponse(member);
    }

    public List<MemberResponse> getAllMembers() {
        return memberRepository.findAll().stream()
                .map(this::convertToResponse)
                .toList();
    }

    private MemberResponse convertToResponse(Member m) {
        MemberResponse r = new MemberResponse();
        r.setMemberNumber(m.getMemberNumber());
        r.setFirstName(m.getFirstName());
        r.setLastName(m.getLastName());
        r.setEmail(m.getEmail());
        r.setJoinDate(m.getJoinDate());
        return r;
    }
}
