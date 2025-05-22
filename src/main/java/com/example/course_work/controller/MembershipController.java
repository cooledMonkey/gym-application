package com.example.course_work.controller;

import com.example.course_work.dto.MembershipInfoDto;
import com.example.course_work.dto.MembershipRequest;
import com.example.course_work.dto.MembershipResponse;
import com.example.course_work.model.Membership;
import com.example.course_work.service.impl.MembershipService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memberships")
public class MembershipController {
    private final MembershipService membershipService;

    @Autowired
    public MembershipController(MembershipService membershipService){
        this.membershipService = membershipService;
    }

    @GetMapping("/")
    public ResponseEntity<List<MembershipResponse>> getMemberships(){
        List<Membership> memberships = membershipService.findAll();
        return ResponseEntity.ok(memberships.stream().map(membershipService::membershipToMembershipResponse).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipResponse> getMembershipById(@PathVariable Long id){
        return  ResponseEntity.ok(membershipService.membershipToMembershipResponse(membershipService.findById(id)));
    }

    @PostMapping("/")
    public ResponseEntity<MembershipResponse> createMembership(@Valid  @RequestBody MembershipRequest membershipRequest){
        return ResponseEntity.ok(membershipService.membershipToMembershipResponse(membershipService
                .save(membershipService.membershipRequestToMembership(membershipRequest))));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembershipResponse> updateMembership(@PathVariable Long id
            , @Valid @RequestBody MembershipRequest membershipRequest){
        return ResponseEntity.ok(membershipService.membershipToMembershipResponse(membershipService
                .update(id, membershipService.membershipRequestToMembership(membershipRequest))));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMembership(@PathVariable Long id){
        membershipService.delete(id);
    }

    @GetMapping("/get-membership-info")
    public ResponseEntity<List<MembershipInfoDto>> getMembershipsInfo(){
        return ResponseEntity.ok(membershipService.getMembershipsInfo());
    }
}
