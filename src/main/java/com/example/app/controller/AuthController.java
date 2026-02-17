package com.example.app.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.app.domain.Member;
import com.example.app.service.MemberService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

	private final MemberService service;
	private final HttpSession session;

	//ログイン画面の表示
	@GetMapping("/login")
	public String showLogin(Model model) {
		model.addAttribute("member", new Member());
		return "login";
	}

	//ログイン情報の受け取り
	@PostMapping("/login")
	public String login(
			@Valid Member member,
			Errors errors) {
		if (errors.hasErrors()) {
			return "login";
		}

		String loginId = member.getLoginId();
		String loginPass = member.getLoginPass();

		if (!service.isCorrectIdAndPassword(loginId, loginPass)) {
			errors.rejectValue("loginPass", "error.incorrect_id_password");
			return "login";
		}

		session.setAttribute("loginId", loginId);
		return "redirect:/member/home";
	}

	//ログアウト
	@PostMapping("/logout")
	public String logout() {
		session.invalidate();
		return "redirect:/login";
	}
}
