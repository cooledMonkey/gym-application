package com.example.course_work.service.impl;

import com.example.course_work.dto.MembershipInfoDto;
import com.example.course_work.dto.MembershipRequest;
import com.example.course_work.dto.MembershipResponse;
import com.example.course_work.exception.ActivityTypeNotFoundException;
import com.example.course_work.exception.MembershipNotFoundException;
import com.example.course_work.model.ActivityType;
import com.example.course_work.model.Membership;
import com.example.course_work.repository.ActivityTypeRepository;
import com.example.course_work.repository.MembershipRepository;
import com.example.course_work.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MembershipServiceImpl implements MembershipService {
    private final MembershipRepository membershipRepository;
    private final ActivityTypeRepository activityTypeRepository;

    @Autowired
    public MembershipServiceImpl(MembershipRepository membershipRepository, ActivityTypeRepository
                             activityTypeRepository){
        this.membershipRepository = membershipRepository;
        this.activityTypeRepository = activityTypeRepository;
    }

    @Override
    public List<MembershipResponse> findAll(){return membershipRepository.findAll().stream()
            .map(this::membershipToMembershipResponse).toList();}

    @Override
    public MembershipResponse findById(Long id){
        return membershipToMembershipResponse(membershipRepository
                .findById(id).orElseThrow(() -> new MembershipNotFoundException(id)));
    }

    @Override
    public MembershipResponse save(MembershipRequest membershipRequest){
        return membershipToMembershipResponse(membershipRepository
                .save(membershipRequestToMembership(membershipRequest)));
    }

    @Override
    public MembershipResponse update(Long id, MembershipRequest membershipRequest){
        if(!membershipRepository.existsById(id)){
            throw new MembershipNotFoundException(id);
        }
        Membership membership = membershipRequestToMembership(membershipRequest);
        membership.setMembershipId(id);
        membership.setClubCards(membershipRepository.findById(id).get().getClubCards());
        return membershipToMembershipResponse(membershipRepository.save(membership));
    }

    @Override
    public void delete(Long id){membershipRepository.deleteById(id);}

    @Override
    public List<MembershipInfoDto> getMembershipsInfo(){
        return membershipRepository.getMembershipFullInfo();
    }

    public MembershipResponse membershipToMembershipResponse(Membership membership){
        return new MembershipResponse(membership.getMembershipId(), membership.getActivityType().getActivityTypeId()
        , membership.getCost(), membership.getSessionsNumber());
    }

    public Membership membershipRequestToMembership(MembershipRequest membershipRequest){
        Optional<ActivityType> optionalActivityType = activityTypeRepository.findById(membershipRequest.getActivityTypeId());
        return optionalActivityType.map(activityType -> {
            Membership membership = new Membership();
            membership.setCost(membershipRequest.getCost());
            membership.setSessionsNumber(membershipRequest.getSessionsNumber());
            membership.setActivityType(activityType);
            return membership;
        }).orElseThrow(() -> new ActivityTypeNotFoundException(membershipRequest.getActivityTypeId()));
    }
}
