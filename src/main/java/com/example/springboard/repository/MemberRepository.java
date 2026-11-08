package com.example.springboard.repository;

import com.example.springboard.dto.MemberDTO;
import com.example.springboard.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class MemberRepository {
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
