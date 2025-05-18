package com.example.course_work.service.impl;

import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.model.ClubCard;
import com.example.course_work.repository.ClubCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClubCardService {
    private final ClubCardRepository clubCardRepository;

    @Autowired
    public ClubCardService(ClubCardRepository clubCardRepository){this.clubCardRepository = clubCardRepository;}

    public List<ClubCard> findAll(){return clubCardRepository.findAll();}

    public ClubCard findById(Long id){return clubCardRepository.findById(id).orElse(null);}

    public ClubCard save(ClubCard clubCard){return clubCardRepository.save(clubCard);}

    public ClubCard update(Long id, ClubCard updatedClubCard){
        if(!clubCardRepository.existsById(id)){
            throw new IllegalArgumentException("Club card not found with id: " + id);
        }
        updatedClubCard.setClubCardId(id);
        return clubCardRepository.save(updatedClubCard);
    }

    public void delete(Long id){clubCardRepository.deleteById(id);}

//    public ClubCard clubCardDtoToClubCard(ClubCardDto clubCardDto){
//        return new ClubCard(clubCardDto.getId(), clubCardDto.getMembershipId(),
//                clubCardDto.getPersonalDiscount(), clubCardDto.getSessionsLeft());
//    }

    public ClubCardResponse clubCardToClubCardDto(ClubCard clubCard){
        return new ClubCardResponse(clubCard.getClubCardId(), clubCard.getMembership().getMembershipId()
        , clubCard.getPersonalDiscount(), clubCard.getSessionsLeft());
    }
}
