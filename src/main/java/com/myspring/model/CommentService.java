package com.myspring.model;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.myspring.dto.CommentDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentService {
	private final CommentDAO commentDAO;
	private final BoardDAO boardDAO;

	@Transactional
	public void insert(CommentDTO comment) {
		boardDAO.dao_replyCnt(comment.getBnum(), 1);
		commentDAO.dao_insert(comment);
	}

	public List<CommentDTO> selectAll(int bnum) {

		return commentDAO.dao_selectAll(bnum);
	}

	public int commentCount(int bnum) {

		return commentDAO.dao_commentCount(bnum);
	}
	
	@Transactional
	public void commentDelete(int bnum,int cnum) {
		boardDAO.dao_replyCnt(bnum, -1);
		commentDAO.dao_commentDelete(cnum);

	}
	
	public CommentDTO read(int cnum) {
		return commentDAO.dao_read(cnum);
	}

}
