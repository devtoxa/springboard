package com.example.springboard.service;


import com.example.springboard.dto.CommentDTO;
import com.example.springboard.repository.BoardRepository;
import com.example.springboard.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final BoardRepository boardRepository;

    @Transactional
    public void insert(CommentDTO comment) {
        boardRepository.dao_replyCnt(comment.getBnum(), 1);
        commentRepository.dao_insert(comment);
    }

    public List<CommentDTO> selectAll(int bnum) {

        return commentRepository.dao_selectAll(bnum);
    }

    public int commentCount(int bnum) {

        return commentRepository.dao_commentCount(bnum);
    }

    @Transactional
    public void commentDelete(int bnum, int cnum) {
        boardRepository.dao_replyCnt(bnum, -1);
        commentRepository.dao_commentDelete(cnum);
    }

    public CommentDTO read(int cnum) {
        return commentRepository.dao_read(cnum);
    }

}
