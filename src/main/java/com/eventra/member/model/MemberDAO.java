package com.eventra.member.model;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class MemberDAO implements MemberDAO_interface {

	// 一個應用程式中,針對一個資料庫 ,共用一個DataSource即可
	private static DataSource ds = null;
	static {
		try {
			Context ctx = new InitialContext();
			ds = (DataSource) ctx.lookup("java:comp/env/jdbc/TJA102G1_2");
		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

//	private static final String INSERT_STMT = "INSERT INTO dept2 (dname,loc) VALUES (?, ?)";
	private static final String GET_ALL_STMT = "SELECT * FROM member";
//	private static final String GET_ONE_STMT = "SELECT deptno , dname, loc FROM dept2 where deptno = ?";
//	private static final String GET_Emps_ByDeptno_STMT = "SELECT empno,ename,job,hiredate,sal,comm,deptno FROM emp2 where deptno = ? order by empno";
	
//	private static final String DELETE_EMPs = "DELETE FROM emp2 where deptno = ?";
//	private static final String DELETE_DEPT = "DELETE FROM dept2 where deptno = ?";	
	
//	private static final String UPDATE = "UPDATE dept2 set dname=?, loc=? where deptno = ?";

	@Override
	public void insert(MemberVO memberVO) {
	}

	@Override
	public void update(MemberVO memberVO) {
	}

	@Override
	public void delete(Integer memberId) {
	}

	@Override
	public MemberVO findByPrimaryKey(Integer memberId) {
		return null;
	}

	@Override
	public List<MemberVO> getAll() {
		List<MemberVO> list = new ArrayList<>();
		
		try(Connection con = ds.getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(GET_ALL_STMT)){
			
			while(rs.next()) {
				MemberVO memberVO = new MemberVO();
				memberVO.setMemberId(rs.getInt(1));
				memberVO.setEmail(rs.getString(2));
				memberVO.setPasswordHash(rs.getString(3));
				memberVO.setFullName(rs.getString(4));
				memberVO.setGender(rs.getString(5));
				memberVO.setNickname(rs.getString(6));
				memberVO.setBirthDate(rs.getDate(7));
				memberVO.setPhoneNumber(rs.getString(8));
				memberVO.setAddress(rs.getString(9));
				memberVO.setCreatedAt(rs.getTimestamp(10));
				memberVO.setUpdatedAt(rs.getTimestamp(11));
				
				list.add(memberVO);
			}
		}catch(SQLException se) {
			se.printStackTrace();
		}
		return list;
	}

	@Override
	public Set<MemberVO> getOrdersByMemberId(Integer memberId) {
		return null;
	}
}