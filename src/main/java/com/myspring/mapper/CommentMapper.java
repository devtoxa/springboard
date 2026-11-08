package com.myspring.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.myspring.dto.CommentDTO;

public interface CommentMapper {
	@Insert("insert into commentboard(userid,content,bnum) values(#{userid},#{content}, #{bnum} )")
	void insert(CommentDTO comment);

	@Update("update board set replyCnt= replyCnt + #{amount} where num =#{bnum}")
	void replyCnt(@Param("bnum") int bnum, @Param("amount") int amount);

	@Select("select * from commentboard where bnum = #{bnum}")
	List<CommentDTO> selectAll(int bnum);

	@Select("select count(*) from commentboard where bnum = #{bnum}")
	int commentCount(int bnum);

	@Delete("delete from commentboard where cnum = #{cnum}")
	void commentDelete(int cnum);

	@Select("select * from commentboard where cnum = #{cnum}")
	CommentDTO read(int cnum);

}
