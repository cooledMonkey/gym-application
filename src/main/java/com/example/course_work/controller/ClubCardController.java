package com.example.course_work.controller;

import com.example.course_work.dto.ChangeMembershipRequest;
import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.service.ClubCardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/club-cards")
@Tag(name = "Клубные карты", description = "Взаимодействие с клубными картами")
public class ClubCardController {
    private final ClubCardService clubCardService;

    @Autowired
    public ClubCardController(ClubCardService clubCardService) {
        this.clubCardService = clubCardService;
    }

    @Operation(summary = "Получить все клубные карты")
    @GetMapping("/")
    public ResponseEntity<List<ClubCardResponse>> getAllClubCard() {
        return ResponseEntity.ok(clubCardService.findAll());
    }

    @Operation(summary = "Получить клубную карту по id")
    @GetMapping("/{id}")
    public ResponseEntity<ClubCardResponse> getClubCardById(@PathVariable Long id) {
        return ResponseEntity.ok(clubCardService.findById(id));
    }

    @Operation(summary = "Обновить клубную карту")
    @PutMapping("/{id}")
    public ResponseEntity<ClubCardResponse> updateClubCard(@PathVariable Long id, @Valid @RequestBody ClubCardRequest updatedClubCardRequest) {
        return ResponseEntity.ok(clubCardService.update(id, updatedClubCardRequest));
    }

    @Operation(summary = "Засчитать клиенту посещение")
    @PatchMapping("/{id}/check-in")
    public ResponseEntity<ClubCardResponse> checkIn(@PathVariable Long id){
        return ResponseEntity.ok(clubCardService.checkIn(id));
    }

    @Operation(summary = "Поменять абонемент")
    @PatchMapping("/{id}/change-membership")
    public ResponseEntity<ClubCardResponse> changeMembership(@PathVariable Long id,
                                                             @RequestBody ChangeMembershipRequest changeMembershipRequest){
        return ResponseEntity.ok(clubCardService.changeMembership(id, changeMembershipRequest));
    }
}
