package com.example.course_work.repository;

import com.example.course_work.model.ClubCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClubCardRepository extends JpaRepository<ClubCard, Long> { }
