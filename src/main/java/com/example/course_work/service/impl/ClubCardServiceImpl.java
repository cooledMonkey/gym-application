package com.example.course_work.service.impl;

import com.example.course_work.dto.ChangeMembershipRequest;
import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.exception.ClubCardNotFoundException;
import com.example.course_work.exception.MembershipNotFoundException;
import com.example.course_work.exception.ZeroSessionsLeftException;
import com.example.course_work.model.ClubCard;
import com.example.course_work.model.Membership;
import com.example.course_work.repository.ClubCardRepository;
import com.example.course_work.repository.MembershipRepository;
import com.example.course_work.service.ClubCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClubCardServiceImpl implements ClubCardService {
    private final ClubCardRepository clubCardRepository;
    private final MembershipRepository membershipRepository;

    @Autowired
    public ClubCardServiceImpl(ClubCardRepository clubCardRepository, MembershipRepository membershipRepository){
        this.clubCardRepository = clubCardRepository;
        this.membershipRepository = membershipRepository;
    }

    @Override
    public List<ClubCardResponse> findAll(){
        return clubCardRepository.findAll().stream().map(this::clubCardToClubCardResponse).toList();
    }

    @Override
    public ClubCardResponse findById(Long id){
        ClubCard clubCard = clubCardRepository.findById(id).orElseThrow(() -> new ClubCardNotFoundException(id));
        return clubCardToClubCardResponse(clubCard);
    }

    @Override
    public ClubCardResponse changeMembership(Long id, ChangeMembershipRequest changeMembershipRequest) {
        if(!clubCardRepository.existsById(id)){
            throw new ClubCardNotFoundException(id);
        }
        ClubCard clubCard = clubCardRepository.findById(id).get();
        var membership = membershipRepository.findById(changeMembershipRequest.getMembershipId()).orElseThrow(() ->
                new MembershipNotFoundException(changeMembershipRequest.getMembershipId()));
        clubCard.setMembership(membership);
        if(clubCard.getPersonalDiscount() <= 0.2F){
            clubCard.setPersonalDiscount(clubCard.getPersonalDiscount() + 0.05F);
        }
        clubCard.setSessionsLeft(membership.getSessionsNumber());
        return clubCardToClubCardResponse((clubCardRepository.save(clubCard)));
    }

    @Override
    public ClubCardResponse checkIn(Long id) {
        ClubCard clubCard = clubCardRepository.findById(id).orElseThrow(() -> new ClubCardNotFoundException(id));
        if(clubCard.getSessionsLeft() == 0){
            throw new ZeroSessionsLeftException();
        }
        clubCard.setSessionsLeft(clubCard.getSessionsLeft() - 1);
        return clubCardToClubCardResponse(clubCardRepository.save(clubCard));
    }

    @Override
    public ClubCardResponse update(Long id, ClubCardRequest updatedClubCardRequest){
        if(!clubCardRepository.existsById(id)){
            throw new ClubCardNotFoundException(id);
        }
        ClubCard clubCard = clubCardRequestToClubCard(updatedClubCardRequest);
        clubCard.setClubCardId(id);
        return clubCardToClubCardResponse(clubCardRepository.save(clubCard));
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
