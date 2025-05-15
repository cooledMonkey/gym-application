package com.example.course_work.service.impl;

import com.example.course_work.model.Client;
import com.example.course_work.model.ClubCard;
import com.example.course_work.repository.ClubCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClubCardService {
    private ClubCardRepository clubCardRepository;

    @Autowired
    public ClubCardService(ClubCardRepository clubCardRepository){
        this.clubCardRepository = clubCardRepository;
    }

    public List<ClubCard> findAll(){
        return clubCardRepository.findAll();
    }

    public ClubCard findById(Long id){
        return clubCardRepository.findById(id).orElse(null);
    }
}
