package com.myspring.model;

import org.springframework.stereotype.Repository;

import com.myspring.dto.MemberDTO;
import com.myspring.mapper.MemberMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class MemberDAO {
	private final MemberMapper mapper;
	public void dao_join(MemberDTO member) {
		mapper.insert(member);
	}
	public int dao_idCheck(String id) {
		return mapper.idCheck(id);
	}
	public MemberDTO dao_loginCheck(String id) {
		// TODO Auto-generated method stub
		return mapper.loginCheck(id);
	}
	public int dao_update(MemberDTO member) {
		
		return  mapper.update(member);
	}
}
