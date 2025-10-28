package com.rljj.memberservice.domain.member.service;

import com.rljj.memberservice.domain.member.controller.dto.SignupRequest;
import com.rljj.switchswitchentity.member.Member;

import java.util.Optional;

public interface MemberService {
    Optional<Member> getOpMemberByName(String name);

    Member getMember(String name);

    Member getMember(Long id);

    void createMember(SignupRequest signupRequest);
}
