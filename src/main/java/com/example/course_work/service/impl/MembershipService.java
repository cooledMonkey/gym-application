package com.example.course_work.service.impl;

import com.example.course_work.dto.MembershipActivityTypeTrainerDto;
import com.example.course_work.dto.MembershipResponse;
import com.example.course_work.exeption.ActivityTypeNotFoundException;
import com.example.course_work.model.ActivityType;
import com.example.course_work.model.Membership;
import com.example.course_work.repository.ActivityTypeRepository;
import com.example.course_work.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MembershipService {
    private final MembershipRepository membershipRepository;
    private final ActivityTypeRepository activityTypeRepository;

    @Autowired
    public MembershipService(MembershipRepository membershipRepository, ActivityTypeRepository
                             activityTypeRepository){
        this.membershipRepository = membershipRepository;
        this.activityTypeRepository = activityTypeRepository;
    }

    public List<Membership> findAll(){return membershipRepository.findAll();}

    public Membership findById(Long id){return membershipRepository.findById(id).orElse(null);}

    public Membership save(Membership membership){return membershipRepository.save(membership);}

    public Membership update(Long id, Membership membership){
        if(!membershipRepository.existsById(id)){
            throw new IllegalArgumentException("Membership not found with id: " + id);
        }
        membership.setMembershipId(id);
        return membershipRepository.save(membership);
    }

    public void delete(Long id){membershipRepository.deleteById(id);}

    public List<MembershipActivityTypeTrainerDto> getMembershipsInfo(){
        return membershipRepository.getMembershipFullInfo();
    }

    public MembershipResponse membershipToMembershipDto(Membership membership){
        return new MembershipResponse(membership.getMembershipId(), membership.getActivityType().getActivityTypeId()
        , membership.getCost(), membership.getSessionsNumber());
    }

    public Membership membershipDtoToMembership(MembershipResponse membershipResponse){
        Optional<ActivityType> optionalActivityType = activityTypeRepository.findById(membershipResponse.getActivityTypeId());
        return optionalActivityType.map(activityType -> {
            Membership membership = new Membership();
            membership.setMembershipId(membershipResponse.getMembershipId());
            membership.setCost(membershipResponse.getCost());
            membership.setSessionsNumber(membershipResponse.getSessionsNumber());
            membership.setActivityType(activityType);
            return membership;
        }).orElseThrow(() -> new ActivityTypeNotFoundException(membershipResponse.getActivityTypeId()));
    }

}
