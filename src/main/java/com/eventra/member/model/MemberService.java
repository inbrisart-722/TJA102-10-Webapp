package com.eventra.member.model;

import java.util.List;
import java.util.Set;

import com.eventra.member.model.*;

public class MemberService {

	private MemberDAO_interface dao;

	public MemberService() {
		dao = new MemberDAO();
	}

	public List<MemberVO> getAll() {
		return dao.getAll();
	}

	public MemberVO getOneMember(Integer memberId) {
		return dao.findByPrimaryKey(memberId);
	}

	public Set<MemberVO> getOrdersByMemberId(Integer memberId) {
		return dao.getOrdersByMemberId(memberId);
	}

	public void deleteMember(Integer memberId) {
		dao.delete(memberId);
	}
}
