package com.myspring.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.myspring.dto.MemberDTO;

public interface MemberMapper {
	@Insert("insert into member(name, id, password, addr) values(#{name}, #{id}, #{password}, #{addr})")
	public void insert(MemberDTO member);

	@Select("select count(*) from member where id = #{id}")
	public int idCheck(String id);

	@Select("select * from member where id = #{id}")
	public MemberDTO loginCheck(String id);

	@Update("update member set name=#{name}, password=#{password}, addr=#{addr} where id = #{id}")
	public int update(MemberDTO member);
}
