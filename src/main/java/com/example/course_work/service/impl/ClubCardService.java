package com.example.course_work.service.impl;

import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.exception.MembershipNotFoundException;
import com.example.course_work.model.ClubCard;
import com.example.course_work.model.Membership;
import com.example.course_work.repository.ClubCardRepository;
import com.example.course_work.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClubCardService {
    private final ClubCardRepository clubCardRepository;
    private final MembershipRepository membershipRepository;

    @Autowired
    public ClubCardService(ClubCardRepository clubCardRepository, MembershipRepository membershipRepository){
        this.clubCardRepository = clubCardRepository;
        this.membershipRepository = membershipRepository;
    }

    public List<ClubCard> findAll(){return clubCardRepository.findAll();}

    public ClubCard findById(Long id){return clubCardRepository.findById(id).orElse(null);}

    public ClubCardResponse save(ClubCardRequest clubCardRequest){
        return clubCardToClubCardResponse(clubCardRepository.save(clubCardRequestToClubCard(clubCardRequest)));
    }

    public ClubCardResponse update(Long id, ClubCardRequest updatedClubCardRequest){
        if(!clubCardRepository.existsById(id)){
            throw new IllegalArgumentException("Club card not found with id: " + id);
        }
        ClubCard clubCard = clubCardRequestToClubCard(updatedClubCardRequest);
        clubCard.setClubCardId(id);
        return clubCardToClubCardResponse(clubCardRepository.save(clubCard));
    }

    public void delete(Long id){clubCardRepository.deleteById(id);}

    public ClubCard clubCardResponseToClubCard(ClubCardResponse clubCardResponse){
        Optional<Membership> optionalMembership = membershipRepository
                .findById(clubCardResponse.getMembershipId());
        return optionalMembership.map((membership) -> {
            ClubCard clubCard = new ClubCard();
            clubCard.setPersonalDiscount(clubCard.getPersonalDiscount());
            clubCard.setSessionsLeft(clubCard.getSessionsLeft());
            clubCard.setMembership(membership);
            return clubCard;
        }).orElseThrow(() ->
                new MembershipNotFoundException(clubCardResponse.getMembershipId()));
    }

    public ClubCard clubCardRequestToClubCard(ClubCardRequest clubCardRequest){
        Optional<Membership> optionalMembership = membershipRepository
                .findById(clubCardRequest.getMembershipId());
        return optionalMembership.map((membership) -> {
            ClubCard clubCard = new ClubCard();
            clubCard.setPersonalDiscount(clubCardRequest.getPersonalDiscount());
            clubCard.setSessionsLeft(clubCardRequest.getSessionsLeft());
            clubCard.setMembership(membership);
            return clubCard;
        }).orElseThrow(() ->
                new MembershipNotFoundException(clubCardRequest.getMembershipId()));
    }

    public ClubCardResponse clubCardToClubCardResponse(ClubCard clubCard){
        return new ClubCardResponse(clubCard.getClubCardId(), clubCard.getMembership().getMembershipId()
        , clubCard.getPersonalDiscount(), clubCard.getSessionsLeft());
    }

}
