package com.example.course_work.service.impl;

import com.example.course_work.dto.MembershipInfoDto;
import com.example.course_work.dto.MembershipRequest;
import com.example.course_work.dto.MembershipResponse;
import com.example.course_work.exception.MembershipNotFoundException;
import com.example.course_work.model.ActivityType;
import com.example.course_work.model.Membership;
import com.example.course_work.model.Trainer;
import com.example.course_work.repository.ActivityTypeRepository;
import com.example.course_work.repository.MembershipRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith({MockitoExtension.class})
class MembershipServiceImplTest {
    @InjectMocks
    private MembershipServiceImpl membershipService;

    @Mock
    private MembershipRepository membershipRepository;

    @Mock
    private ActivityTypeRepository activityTypeRepository;

    @Test
    void testFindAll() {
        Long id = 1L;
        List<MembershipResponse> membershipResponse = List.of(new MembershipResponse(id, id, 100F, 100));
        Membership membership = new Membership(id, new ActivityType(id, "name",
                new Trainer(), List.of()), 100F, 100, List.of());
        when(membershipRepository.findAll()).thenReturn(List.of(membership));
        List<MembershipResponse> membershipResponseResult = membershipService.findAll();
        assertEquals(membershipResponse, membershipResponseResult);
        verify(membershipRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        Long id = 1L;
        MembershipResponse membershipResponse = new MembershipResponse(id, id, 100F, 100);
        Membership membership = new Membership(id, new ActivityType(id, "name",
                new Trainer(), List.of()), 100F, 100, List.of());
        when(membershipRepository.findById(id)).thenReturn(Optional.of(membership));
        MembershipResponse membershipResponseResult = membershipService.findById(id);
        assertEquals(membershipResponse, membershipResponseResult);
        verify(membershipRepository, times(1)).findById(id);
    }

    @Test
    void testSave() {
        Long id = 1L;
        MembershipResponse membershipResponse = new MembershipResponse(id, id, 100F, 100);
        MembershipRequest membershipRequest = new MembershipRequest(id, 100F, 100);
        Membership membershipResult = new Membership(id, new ActivityType(id, "name",
                new Trainer(), List.of()), 100F, 100, List.of());
        Membership membershipToSave = new Membership(new ActivityType(id, "name",
                new Trainer(), List.of()), 100F, 100, List.of());

        when(membershipRepository.save(membershipToSave)).thenReturn(membershipResult);
        when(activityTypeRepository.findById(id)).thenReturn(Optional.of(new ActivityType(id, "name",
                new Trainer(), List.of())));

        MembershipResponse membershipResponseResult = membershipService.save(membershipRequest);
        assertEquals(membershipResponse, membershipResponseResult);
        verify(membershipRepository, times(1)).save(membershipToSave);
    }

    @Test
    void testUpdateIfExists() {
        Long id = 1L;
        MembershipResponse membershipResponse = new MembershipResponse(id, id, 100F, 100);
        MembershipRequest membershipRequest = new MembershipRequest(id, 100F, 100);
        Membership membership = new Membership(id, new ActivityType(id, "name",
                new Trainer(), List.of()), 100F, 100, List.of());

        when(membershipRepository.save(membership)).thenReturn(membership);
        when(membershipRepository.existsById(id)).thenReturn(true);
        when(membershipRepository.findById(id)).thenReturn(Optional.of(membership));
        when(activityTypeRepository.findById(id)).thenReturn(Optional.of(new ActivityType(id, "name",
                new Trainer(), List.of())));

        assertEquals(membershipResponse, membershipService.update(id, membershipRequest));

        verify(membershipRepository, times(1)).save(membership);
    }

    @Test
    void testUpdateIfNotExists() {
        Long id = 1L;
        MembershipRequest membershipRequest = new MembershipRequest(id, 100F, 100);
        Membership membership = new Membership(id, new ActivityType(id, "name",
                new Trainer(), List.of()), 100F, 100, List.of());

        when(membershipRepository.existsById(id)).thenReturn(false);

        assertThrows(MembershipNotFoundException.class, () -> membershipService.update(id, membershipRequest));

        verify(membershipRepository, times(0)).save(membership);
    }

    @Test
    void testDelete() {
        Long id = 1L;
        doNothing().when(membershipRepository).deleteById(id);
        membershipService.delete(id);
        verify(membershipRepository, times(1)).deleteById(id);
    }

    @Test
    void testGetMembershipsInfo() {
        List<MembershipInfoDto> membershipInfoDto = List.of(new MembershipInfoDto("name", "lastName",
                "firstName", "patronymic", 100F, 10));
        when(membershipRepository.getMembershipFullInfo()).thenReturn(membershipInfoDto);
        assertEquals(membershipInfoDto, membershipService.getMembershipsInfo());
        verify(membershipRepository, times(1)).getMembershipFullInfo();
    }
}