package com.example.course_work.repository;

import com.example.course_work.dto.MembershipInfoDto;
import com.example.course_work.model.Membership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {
    @Query("SELECT NEW com.example.course_work.dto.MembershipInfoDto(at.name, t.lastName, t.firstName, t.patronymic, " +
            "m.cost, m.sessionsNumber) FROM Membership m JOIN m.activityType at " +
            "JOIN at.trainerId t")
    List<MembershipInfoDto> getMembershipFullInfo();

//    @Query("SELECT at.name, t.lastName, t.firstName, t.patronymic, " +
//            "m.cost, m.sessionsNumber FROM Membership m JOIN m.activityType at " +
//            "JOIN at.trainerId t")
}

