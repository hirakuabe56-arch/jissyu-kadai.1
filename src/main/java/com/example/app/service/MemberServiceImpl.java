package com.example.app.service;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.domain.Member;
import com.example.app.mapper.MemberMapper;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(rollbackFor = Exception.class)
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

	private final MemberMapper memberMapper;

	@Override
	public List<Member> serchAll() {
		return memberMapper.selectMembers();
	}

	@Override
	public void save(Member member) {
		String hashed = BCrypt.hashpw(member.getLoginPass(), BCrypt.gensalt());
		member.setLoginPass(hashed);
		memberMapper.addMember(member);
	}

	@Override
	public boolean isCorrectIdAndPassword(String loginId, String loginPass) {
		Member member = memberMapper.selectByLoginId(loginId);

		if (member == null) {
			return false;
		}

		if (!BCrypt.checkpw(loginPass, member.getLoginPass())) {
			return false;
		}

		return true;
	}
}
