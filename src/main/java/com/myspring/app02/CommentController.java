package com.myspring.app02;

import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.myspring.dto.BoardDTO;
import com.myspring.dto.CommentDTO;
import com.myspring.dto.MemberDTO;
import com.myspring.model.BoardService;
import com.myspring.model.CommentService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("reply/")
@RequiredArgsConstructor
public class CommentController {

	private final CommentService commentService;
	private final BoardService boardService;

	@PostMapping("commentInsert")
	public String commentInsert(@RequestBody CommentDTO comment, HttpSession session) {
		String id = ((MemberDTO) session.getAttribute("sMember")).getId();
		System.out.println(id);
		System.out.println(comment.getBnum());
		comment.setUserid(id);
		commentService.insert(comment);
		return "success";
	}

	// 댓글 전체보기
	@GetMapping("commentList/{num}")
	public ResponseEntity<HashMap<String, Object>> getCommentList(Model model, @PathVariable int num) {

		List<CommentDTO> carr = commentService.selectAll(num);
		BoardDTO board = boardService.view(num);
		HashMap<String, Object> hm = new HashMap<String, Object>();
		int count = board.getReplyCnt();
		hm.put("carr", carr);
		hm.put("count", count);
		model.addAttribute("comments", carr);
		return new ResponseEntity<>(hm, HttpStatus.OK);
	}

	@GetMapping("commentCount/{num}")
	public ResponseEntity<Integer> getCommentCount(Model model, @PathVariable int num) {
		int cCount = commentService.commentCount(num);
		model.addAttribute("cCount", cCount);
		return new ResponseEntity<>(cCount, HttpStatus.OK);
	}
	
	
	@DeleteMapping("delete/{bnum}/{cnum}")
	@ResponseBody
	public ResponseEntity<Integer> deleteComment(Model model,@PathVariable int bnum, @PathVariable int cnum) {
		commentService.commentDelete(bnum, cnum);
		return new ResponseEntity<>(cnum, HttpStatus.OK);
	}
}
