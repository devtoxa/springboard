package com.example.springboard.dto;
import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;
// @Data : getter,setter,생성자, hashcode, toString 등 생성
@Data
public class BoardDTO {
	// 글번호, 제목, 내용, 작성자, 글쓴날짜, 조회수,댓글 수
	private int num;
	private String title;
	private String content;
	private String writer;
	private LocalDateTime regdate;
	private int hitcount;
	private int replyCnt;

}
