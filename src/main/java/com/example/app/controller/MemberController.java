package com.example.app.controller;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.app.domain.Member;
import com.example.app.service.MemberService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/members")
public class MemberController {

	private final MemberService service;

	//メンバー一覧
	@GetMapping
	public String all(Model model) {
		model.addAttribute("members", service.serchAll());
		return "members";
	}

	//会員の追加
	@GetMapping("/add")
	public String add(Model model) {
		Member member = new Member();
		model.addAttribute("member", member);
		return "addMember";
	}

	@PostMapping("/add")
	public String add(@Valid Member member, Errors errors) {
		if (errors.hasErrors()) {
			return "addMember";
		}

		service.save(member);
		return "redirect:/members";
	}
}
