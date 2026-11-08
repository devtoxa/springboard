package com.example.springboard.mapper;

import com.example.springboard.dto.CommentDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CommentMapper {
	@Insert("insert into commentBoard(userid,content,bnum) values(#{userid},#{content}, #{bnum} )")
	void insert(CommentDTO comment);

	@Update("update board set replyCnt= replyCnt + #{amount} where num =#{bnum}")
	void replyCnt(@Param("bnum") int bnum, @Param("amount") int amount);

	@Select("select * from commentBoard where bnum = #{bnum}")
	List<CommentDTO> selectAll(int bnum);

	@Select("select count(*) from commentBoard where bnum = #{bnum}")
	int commentCount(int bnum);

	@Delete("delete from commentBoard where cnum = #{cnum}")
	void commentDelete(int cnum);

	@Select("select * from commentBoard where cnum = #{cnum}")
	CommentDTO read(int cnum);

}
