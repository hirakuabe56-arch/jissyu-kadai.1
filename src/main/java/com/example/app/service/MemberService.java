package com.example.app.service;

import java.util.List;

import com.example.app.domain.Member;

public interface MemberService {

	List<Member> serchAll();

	void save(Member member);
	
	boolean isCorrectIdAndPassword(String loginId, String loginPass);
}
