package com.myspring.model;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.myspring.dto.CommentDTO;
import com.myspring.mapper.CommentMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CommentDAO {
	 private final CommentMapper commentMapper;

	 public void dao_insert(CommentDTO comment) {
		 commentMapper.insert(comment);
		
	 }

	 public List<CommentDTO> dao_selectAll(int bnum) {
		
		return commentMapper.selectAll(bnum);
	 }

	 public int dao_commentCount(int bnum) {
		
		 return commentMapper.commentCount(bnum);
	 }

	 public void dao_commentDelete(int cnum) { 
		  commentMapper.commentDelete(cnum);
		
	 }

	 public CommentDTO dao_read(int cnum) {
		
		return  commentMapper.read(cnum);
	 }
}
