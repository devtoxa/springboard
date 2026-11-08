package com.example.springboard.service;

import com.example.springboard.dto.BoardDTO;
import com.example.springboard.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;


@Service
public class BoardService {
    @Autowired
    BoardRepository dao;

    // 추가
    public void insert(BoardDTO board) {

        dao.dao_insert(board);
    }

    public List<BoardDTO> list(HashMap<String, Object> hm) {
        return dao.dao_list(hm);
    }

    public BoardDTO view(int num) {
        return dao.dao_view(num);
    }

    public void delete(int num) {
        dao.dao_delete(num);
    }

    public void update(BoardDTO board) {
        dao.dao_update(board);

    }

    public int count() {

        return dao.dao_count();
    }

    public int searchCount(HashMap<String, Object> hm) {
        return dao.dao_searchCount(hm);
    }

    public void hit(int num) {
        dao.dao_hit(num);

    }
}
