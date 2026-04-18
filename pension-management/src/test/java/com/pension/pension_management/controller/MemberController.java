package com.pension.pension_management.controller;

import com.pension.pension_management.dto.MemberResponse;
import com.pension.pension_management.entity.Member;
import com.pension.pension_management.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    @Operation(summary = "Create new pension member")
    public ResponseEntity<MemberResponse> create(@RequestBody Member member) {
        return ResponseEntity.ok(memberService.createMember(member));
    }

    @GetMapping("/{memberNumber}")
    public ResponseEntity<MemberResponse> getOne(@PathVariable String memberNumber) {
        return ResponseEntity.ok(memberService.getMember(memberNumber));
    }

    @GetMapping
    public List<MemberResponse> getAll() {
        return memberService.getAllMembers();
    }
}