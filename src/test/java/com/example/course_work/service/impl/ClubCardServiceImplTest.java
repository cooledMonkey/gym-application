package com.example.course_work.service.impl;

import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;
import com.example.course_work.exception.ClubCardNotFoundException;
import com.example.course_work.model.ClubCard;
import com.example.course_work.model.Membership;
import com.example.course_work.repository.ClubCardRepository;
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
class ClubCardServiceImplTest {

    @InjectMocks
    private ClubCardServiceImpl clubCardService;

    @Mock
    private ClubCardRepository clubCardRepository;

    @Mock
    private MembershipRepository membershipRepository;

    @Test
    void testFindAll() {
        Long id = 1L;
        List<ClubCardResponse> clubCardResponse = List.of(new ClubCardResponse(id, id, 0F, 10));
        Membership membership = new Membership();
        membership.setMembershipId(id);
        ClubCard clubCard = new ClubCard(id, membership, 0F, 10);
        when(clubCardRepository.findAll()).thenReturn(List.of(clubCard));
        assertEquals(clubCardResponse, clubCardService.findAll());
        verify(clubCardRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        Long id = 1L;
        ClubCardResponse clubCardResponse = new ClubCardResponse(id, id, 0F, 10);
        Membership membership = new Membership();
        membership.setMembershipId(id);
        ClubCard clubCard = new ClubCard(id, membership, 0F, 10);
        when(clubCardRepository.findById(id)).thenReturn(Optional.of(clubCard));
        assertEquals(clubCardResponse, clubCardService.findById(id));
        verify(clubCardRepository, times(1)).findById(id);
    }

    @Test
    void testFindByIdIfNotExist() {
        Long id = 1L;
        Membership membership = new Membership();
        membership.setMembershipId(id);
        when(clubCardRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(ClubCardNotFoundException.class, () -> clubCardService.findById(id));
        verify(clubCardRepository, times(1)).findById(id);
    }

    @Test
    void testUpdate() {
        Long id = 1L;
        ClubCardResponse clubCardResponse = new ClubCardResponse(id, id, 0F, 10);
        ClubCardRequest clubCardRequest = new ClubCardRequest(id, 0F, 10);
        Membership membership = new Membership();
        membership.setMembershipId(id);
        ClubCard clubCard = new ClubCard(id, membership, 0F, 10);
        when(clubCardRepository.save(clubCard)).thenReturn(clubCard);
        when(clubCardRepository.existsById(id)).thenReturn(true);
        when(membershipRepository.findById(id)).thenReturn(Optional.of(membership));
        assertEquals(clubCardResponse, clubCardService.update(id, clubCardRequest));
        verify(clubCardRepository, times(1)).save(clubCard);
    }

    @Test
    void testUpdateIfNotExist() {
        Long id = 1L;
        ClubCardRequest clubCardRequest = new ClubCardRequest(id, 0F, 10);
        Membership membership = new Membership();
        membership.setMembershipId(id);
        ClubCard clubCard = new ClubCard(id, membership, 0F, 10);
        when(clubCardRepository.existsById(id)).thenReturn(false);
        assertThrows(ClubCardNotFoundException.class, () -> clubCardService.update(id, clubCardRequest));
        verify(clubCardRepository, times(0)).save(clubCard);
    }

    @Test
    void testCheckIn(){
        Long id = 1L;
        Membership membership = new Membership();
        membership.setMembershipId(id);
        ClubCardResponse clubCardResponse = new ClubCardResponse(id, id, 0F, 9);
        ClubCard clubCard = new ClubCard(id, membership, 0F, 10);
        ClubCard clubCardAfterCheckIn = new ClubCard(id, membership, 0F, 9);
        when(clubCardRepository.save(clubCard)).thenReturn(clubCardAfterCheckIn);
        when(clubCardRepository.findById(id)).thenReturn(Optional.of(clubCard));
        assertEquals(clubCardResponse, clubCardService.checkIn(id));
        verify(clubCardRepository, times(1)).save(clubCardAfterCheckIn);
    }

    @Test
    void testCheckInIfNotExist(){
        Long id = 1L;
        Membership membership = new Membership();
        membership.setMembershipId(id);
        ClubCard clubCardAfterCheckIn = new ClubCard(id, membership, 0F, 9);
        when(clubCardRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(ClubCardNotFoundException.class, () -> clubCardService.checkIn(id));
        verify(clubCardRepository, times(0)).save(clubCardAfterCheckIn);
    }
}