package com.example.course_work.service;

import com.example.course_work.dto.ClubCardRequest;
import com.example.course_work.dto.ClubCardResponse;

import java.util.List;

public interface ClubCardService {

    List<ClubCardResponse> findAll();

    ClubCardResponse findById(Long id);

    ClubCardResponse save(ClubCardRequest clubCardRequest);

    ClubCardResponse update(Long id, ClubCardRequest updatedClubCardRequest);

    void delete(Long id);
}
