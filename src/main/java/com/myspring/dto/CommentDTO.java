package com.myspring.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CommentDTO {
	private int cnum;
	private String userid;
	private String content;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern="yyyy-MM-dd", timezone="Asia/Seoul")
	private Date regdate;
	private String writer;
	private int bnum; // board와 연관된 키 (외래키)
}
