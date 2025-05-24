package com.example.course_work.controller;

import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.model.ClubCard;
import com.example.course_work.service.impl.ClientService;
import com.example.course_work.service.impl.ClubCardService;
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
    public ClubCardController(ClientService clientService, ClubCardService clubCardService) {
        this.clubCardService = clubCardService;
    }

    @Operation(summary = "Получить все клубные карты")
    @GetMapping("/")
    public ResponseEntity<List<ClubCardResponse>> getAllClubCard() {
        List<ClubCard> clubCards = clubCardService.findAll();
        List<ClubCardResponse> clubCardDto = clubCards.stream().map(clubCardService::clubCardToClubCardResponse).toList();
        return ResponseEntity.ok(clubCardDto);
    }

    @Operation(summary = "Получить клубную карту по id")
    @GetMapping("/{id}")
    public ResponseEntity<ClubCardResponse> getClubCardById(@PathVariable Long id){
        ClubCard clubCard = clubCardService.findById(id);
        return ResponseEntity.ok(clubCardService.clubCardToClubCardResponse(clubCard));
    }

    //наверное не надо если создается с client одновременно
//    @PostMapping("/")
//    public ResponseEntity<ClubCardResponse> createClubCard(@RequestBody ClubCardRequest clubCardRequest){
//        return ResponseEntity.ok(clubCardService.save(clubCardRequest));
//    }

    @Operation(summary = "Обновить клубную карту")
    @PutMapping("/{id}")
    public ResponseEntity<ClubCardResponse> updateClubCard(@PathVariable Long id, @Valid @RequestBody ClubCardRequest updatedClubCardRequest){
        return ResponseEntity.ok(clubCardService.update(id, updatedClubCardRequest));
    }

    //и удаляться должна тоже
//    @DeleteMapping("/{id}")
//    @ResponseStatus(HttpStatus.NO_CONTENT)
//    public void deleteClubCard(@PathVariable Long id){
//        clubCardService.delete(id);
//    }
}
