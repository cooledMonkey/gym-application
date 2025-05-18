package com.example.course_work.controller;

import com.example.course_work.dto.MembershipActivityTypeTrainerDto;
import com.example.course_work.service.impl.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/memberships")
public class MembershipController {
    private MembershipService membershipService;

    @Autowired
    public MembershipController(MembershipService membershipService){
        this.membershipService = membershipService;
    }

    @GetMapping("/get-membership-info")
    public ResponseEntity<List<MembershipActivityTypeTrainerDto>> getMembershipsInfo(){
        return ResponseEntity.ok(membershipService.getMembershipsInfo());
    }
}
