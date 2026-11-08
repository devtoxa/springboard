package com.example.springboard.repository;

import com.example.springboard.dto.BoardDTO;
import com.example.springboard.mapper.BoardMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;



@Repository
public class BoardRepository {
	@Autowired
	private BoardMapper mapper;

	// 추가
	public void dao_insert(BoardDTO board) {
		mapper.insert(board);
	}

	public void dao_delete(int num) {
		mapper.delete(num);
	}

	public List<BoardDTO> dao_list(HashMap<String, Object> hm) {
		return mapper.list(hm);
	}

	public BoardDTO dao_view(int num) {
		return mapper.view(num);
	}
	public  void dao_hit(int num){
		mapper.hit(num);
	}

	public void dao_update(BoardDTO board) {
		mapper.update(board);

	}

	public void dao_replyCnt(int bnum, int amount) {
		mapper.replyCnt(bnum, amount);

	}

	public int dao_count() {

		return mapper.count();
	}

	public int dao_searchCount(HashMap<String, Object> hm) {
		return mapper.searchCount(hm);
	}
}

