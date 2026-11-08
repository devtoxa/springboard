package com.myspring.model;

import org.springframework.stereotype.Service;

import com.myspring.dto.MemberDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
	private final MemberDAO dao;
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
