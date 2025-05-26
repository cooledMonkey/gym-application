package com.example.course_work.service;

import com.example.course_work.dto.MembershipInfoDto;
import com.example.course_work.dto.MembershipRequest;
import com.example.course_work.dto.MembershipResponse;

import java.util.List;

public interface MembershipService {

    List<MembershipResponse> findAll();

    MembershipResponse findById(Long id);

    MembershipResponse save(MembershipRequest membershipRequest);

    MembershipResponse update(Long id, MembershipRequest membershipRequest);

    void delete(Long id);

    List<MembershipInfoDto> getMembershipsInfo();
}
