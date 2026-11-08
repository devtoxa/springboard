package com.example.springboard.service;

import com.example.springboard.dto.MemberDTO;
import com.example.springboard.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository dao;

    public void join(MemberDTO member) {
        dao.dao_join(member);
    }

    public int idCheck(String id) {
        return dao.dao_idCheck(id);
    }

    public MemberDTO loginCheck(String id) {
        return dao.dao_loginCheck(id);
    }

    public int update(MemberDTO member) {
        // TODO Auto-generated method stub
        return dao.dao_update(member);
    }
}
