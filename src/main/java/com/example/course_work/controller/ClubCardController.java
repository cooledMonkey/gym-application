package com.example.course_work.controller;

import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.model.ClubCard;
import com.example.course_work.service.impl.ClientService;
import com.example.course_work.service.impl.ClubCardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/club-cards")
public class ClubCardController {
    private final ClubCardService clubCardService;

    @Autowired
    public ClubCardController(ClientService clientService, ClubCardService clubCardService) {
        this.clubCardService = clubCardService;
    }

    @GetMapping("/")
    public ResponseEntity<List<ClubCardResponse>> getAllClubCard() {
        List<ClubCard> clubCards = clubCardService.findAll();
        List<ClubCardResponse> clubCardDto = clubCards.stream().map(clubCardService::clubCardToClubCardResponse).toList();
        return ResponseEntity.ok(clubCardDto);
    }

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

    @PutMapping("/{id}")
    public ResponseEntity<ClubCardResponse> updateClubCard(@PathVariable Long id, @Valid @RequestBody ClubCardRequest updatedClubCardRequest){
        return ResponseEntity.ok(clubCardService.update(id, updatedClubCardRequest));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClubCard(@PathVariable Long id){
        clubCardService.delete(id);
    }
}
