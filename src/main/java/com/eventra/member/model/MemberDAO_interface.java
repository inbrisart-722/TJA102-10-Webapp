package com.eventra.member.model;

import java.util.*;

import com.eventra.member.model.*;

public interface MemberDAO_interface {
	public void insert(MemberVO memberVO);

	public void update(MemberVO memberVO);

	public void delete(Integer memberId);

	public MemberVO findByPrimaryKey(Integer memberId);

	public List<MemberVO> getAll();

	// 查詢某部門的員工(一對多)(回傳 Set)
	public Set<MemberVO> getOrdersByMemberId(Integer memberId);
}
