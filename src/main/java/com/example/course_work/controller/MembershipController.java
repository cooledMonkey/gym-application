package com.example.course_work.controller;

import com.example.course_work.dto.MembershipInfoDto;
import com.example.course_work.dto.MembershipRequest;
import com.example.course_work.dto.MembershipResponse;
import com.example.course_work.service.impl.MembershipService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memberships")
@Tag(name = "Абонементы", description = "Взаимодействие с абонементами")
public class MembershipController {
    private final MembershipService membershipService;

    @Autowired
    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @Operation(summary = "Получить все абонементы")
    @GetMapping("/")
    public ResponseEntity<List<MembershipResponse>> getMemberships() {
        return ResponseEntity.ok(membershipService.findAll());
    }

    @Operation(summary = "Получить абонемент по id")
    @GetMapping("/{id}")
    public ResponseEntity<MembershipResponse> getMembershipById(@PathVariable Long id) {
        return ResponseEntity.ok(membershipService.findById(id));
    }

    @Operation(summary = "Добавить новый абонемент")
    @PostMapping("/")
    public ResponseEntity<MembershipResponse> createMembership(@Valid @RequestBody MembershipRequest membershipRequest) {
        return ResponseEntity.ok(membershipService.save(membershipRequest));
    }

    @Operation(summary = "Обновить абонемент")
    @PutMapping("/{id}")
    public ResponseEntity<MembershipResponse> updateMembership(@PathVariable Long id
            , @Valid @RequestBody MembershipRequest membershipRequest) {
        return ResponseEntity.ok(membershipService.update(id, membershipRequest));
    }

    @Operation(summary = "Удалить абонемент по id")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMembership(@PathVariable Long id) {
        membershipService.delete(id);
    }

    @Operation(summary = "Получить все абонементы с информацией о тренере и активности")
    @GetMapping("/membership-info")
    public ResponseEntity<List<MembershipInfoDto>> getMembershipsInfo() {
        return ResponseEntity.ok(membershipService.getMembershipsInfo());
    }
}
