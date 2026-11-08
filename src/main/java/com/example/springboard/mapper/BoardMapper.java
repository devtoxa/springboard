package com.example.springboard.mapper;

import com.example.springboard.dto.BoardDTO;
import org.apache.ibatis.annotations.*;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface BoardMapper {

    @Insert("insert into board(title, writer, content) values( #{title}, #{writer}, #{content} )")
    public void insert(BoardDTO board);

    @Select("<script>"
            + "SELECT * FROM board "
            + "<if test='searchField != null and searchField != \"\" and searchWord != null and searchWord != \"\"'>"
            + "WHERE ${searchField} LIKE CONCAT('%', #{searchWord}, '%') "
            + "</if>"
            + "ORDER BY num DESC LIMIT #{pageStart}, #{pageSize}"
            + "</script>")
    public List<BoardDTO> list(HashMap<String, Object> hm);

    @Select("select * from board where num=#{num}")
    public BoardDTO view(int num);

    @Select("select count(*) from board")
    public int count();

    @Delete("delete from board where num = #{num}")
    public void delete(int num);

    @Update("update board set title=#{title}, content=#{content} where num = #{num}")
    public void update(BoardDTO board);

    @Update("update board set replyCnt= replyCnt + #{amount} where num = #{bnum}")
    public void replyCnt(@Param("bnum") int bnum, @Param("amount") int amount);

    @Select("<script>"
            + "SELECT count(*) FROM board "
            + "<if test='searchField != null and searchField != \"\" and searchWord != null and searchWord != \"\"'>"
            + "WHERE ${searchField} LIKE CONCAT('%', #{searchWord}, '%') "
            + "</if>"
            + "</script>")
    public int searchCount(HashMap<String, Object> hm);

    @Update("update board set hitcount = hitcount + 1 where num = #{num}")
    void hit(int num);
}