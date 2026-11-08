package com.myspring.app02;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.myspring.dto.MemberDTO;
import com.myspring.model.MemberService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@RequestMapping("member/")
@RequiredArgsConstructor
@Controller
public class MemberController {
	private final MemberService mservice;

	@GetMapping("update")
	public String update(HttpSession session, Model model) {
		MemberDTO memberDTO = mservice.loginCheck(((MemberDTO) session.getAttribute("sMember")).getId());
		model.addAttribute("member", memberDTO);
		return "member/update";
	}

	@PutMapping("update")
	@ResponseBody
	public String update(@RequestBody MemberDTO member, HttpSession session) {
		int result = mservice.update(member);
		session.removeAttribute("sMember");
		session.setAttribute("sMember", member);
		if (result > 0) {
			return "success";
		} else {
			return "fail";
		}
	}

	@GetMapping("login")
	public String login() {
		return "member/login";
	}

	@GetMapping("logout")
	public String logout(HttpSession session) {
//		session.removeAttribute("sMember");
		session.invalidate();
		return "member/login";
	}

	@PostMapping("login")
	@ResponseBody
	public String loginCheck(@RequestBody MemberDTO member, HttpSession session) {
		MemberDTO memberDTO = mservice.loginCheck(member.getId());
		if (memberDTO == null) {
			return "no";
		}
		if (memberDTO.getPassword().equals(member.getPassword())) {
			session.setAttribute("sMember", memberDTO);

			return "success";
		} else {
			return "fail";
		}
	}

	@GetMapping("join")
	public String join() {
		return "member/join";
	}

	@PostMapping("join")
	@ResponseBody
	public String join(@RequestBody MemberDTO member) {
		// id 중복확인

		int flag = mservice.idCheck(member.getId());
		if (flag == 0) {
			mservice.join(member);
			return "success";
		} else {
			return "fail";
		}
	}

}
