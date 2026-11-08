package com.example.springboard.repository;

import com.example.springboard.dto.CommentDTO;
import com.example.springboard.mapper.CommentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CommentRepository {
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
