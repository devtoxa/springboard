package com.myspring.app02;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.myspring.dto.BoardDTO;
import com.myspring.dto.PageDTO;
import com.myspring.model.BoardService;

@Controller
@RequestMapping("board/")
public class BoardController {
	@Autowired
	private BoardService bservice;

	// 게시글 추가
	@PostMapping("insert")
	public String insert(@ModelAttribute BoardDTO board) {
		bservice.insert(board);
		return "redirect:list";
	}

	@GetMapping("list")
	public String list(Model model, @RequestParam(value = "pageNum", defaultValue = "1") String pageNum,
			@RequestParam(value = "searchField", defaultValue = "") String searchField,
			@RequestParam(value = "searchWord", defaultValue = "") String searchWord) {
		int currentPage = Integer.parseInt(pageNum);
		int pageSize = 5;
		HashMap<String, Object> hm = new HashMap<String, Object>();
		int pageStart = (currentPage - 1) * pageSize;
		hm.put("pageStart", pageStart);
		hm.put("pageSize", pageSize);
		hm.put("searchField", searchField);
		hm.put("searchWord", searchWord);

		List<BoardDTO> arr = bservice.list(hm);
		int count = bservice.searchCount(hm);
		PageDTO pageDTO = new PageDTO(count, currentPage, pageSize);
		pageDTO.setSearchField(searchField);
		pageDTO.setCurrentPage(currentPage);
		model.addAttribute("boards", arr);
		model.addAttribute("p", pageDTO);
		model.addAttribute("count", count);
		return "board/boardList";
	}

	@GetMapping("insert")
	public String insert() {
		return "board/boardInsert";
	}

	@GetMapping("view")
	public String view(int num, Model model) {
		BoardDTO board = bservice.view(num);
		model.addAttribute("board", board);
		return "board/boardView";
	}

	@DeleteMapping("delete/{num}")
	@ResponseBody
	public String delete(@PathVariable("num") int num) {
		bservice.delete(num);
		return num + "";
	}

	@GetMapping("update/{num}")
	public String update(@PathVariable("num") int num, Model model) {
		BoardDTO board = bservice.view(num);
		model.addAttribute("board", board);
		return "board/boardUpdate";
	}

	@PutMapping("update")
	@ResponseBody
	public String update(@RequestBody BoardDTO board) {
		System.out.println(board);
		bservice.update(board);
		return board.getNum() + "";
	}

}
