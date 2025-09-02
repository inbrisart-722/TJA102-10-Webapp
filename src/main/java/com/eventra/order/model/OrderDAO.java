package com.eventra.order.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class OrderDAO implements OrderDAO_interface {

	private static DataSource ds = null;

	static {
		try {
			Context ctx = new InitialContext();
			ds = (DataSource) ctx.lookup("java:comp/env/jdbc/TJA102G1_2");
		} catch (NamingException ignored) {
		}
		;
	}

	private static final String INSERT_STMT = "insert into `order` (order_status, member_id, total_amount, total_quantity, created_at) values (?, ?, ?, ?, ?)";

	private static final String GET_ALL_STMT = "select * from `order` order by order_id ASC";

	private static final String GET_ONE_STMT = "select * from `order` where order_id = ?";

	private static final String DELETE = "delete from `order` where order_id = ?";

	private static final String UPDATE = "update `order` set order_status= ?, member_id = ?, total_amount= ?, total_quantity= ?, cancelled_at= ?, created_at= ?, updated_at= ? where order_id= ?";

	@Override
	public void insert(OrderVO orderVO) {
		try (Connection con = ds.getConnection(); PreparedStatement pstmt = con.prepareStatement(INSERT_STMT)) {
			pstmt.setString(1, orderVO.getOrderStatus());
			pstmt.setInt(2, orderVO.getMemberId());
			pstmt.setInt(3, orderVO.getTotalAmount());
			pstmt.setInt(4, orderVO.getTotalQuantity());
			pstmt.setTimestamp(5, orderVO.getCreatedAt());
			pstmt.executeUpdate();
		} catch (SQLException se) {
			se.printStackTrace();
		}
	}

	@Override
	public void update(OrderVO orderVO) {
		try (Connection con = ds.getConnection(); PreparedStatement pstmt = con.prepareStatement(UPDATE)) {
			pstmt.setString(1, orderVO.getOrderStatus());
			pstmt.setInt(2, orderVO.getMemberId());
			pstmt.setInt(3, orderVO.getTotalAmount());
			pstmt.setInt(4, orderVO.getTotalQuantity());
			pstmt.setTimestamp(5, orderVO.getCancelledAt());
			pstmt.setTimestamp(6, orderVO.getCreatedAt());
			pstmt.setTimestamp(7, orderVO.getUpdatedAt());
			pstmt.setInt(8, orderVO.getOrderId());
			pstmt.executeUpdate();
		} catch (SQLException se) {
			se.printStackTrace();
		}
	}

	@Override
	public void delete(Integer orderId) {
		try (Connection con = ds.getConnection(); PreparedStatement pstmt = con.prepareStatement(DELETE)) {
			pstmt.setInt(1, orderId);
			pstmt.executeUpdate();
		} catch (SQLException se) {
			se.printStackTrace();
		}
	}

	@Override
	public OrderVO findByPrimaryKey(Integer orderId) {
		OrderVO orderVO = null;
		ResultSet rs = null;
		try (Connection con = ds.getConnection(); PreparedStatement pstmt = con.prepareStatement(GET_ONE_STMT)) {
			pstmt.setInt(1, orderId);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				orderVO = new OrderVO();
				orderVO.setOrderId(rs.getInt(1));
				orderVO.setOrderStatus(rs.getString(2));
				orderVO.setMemberId(rs.getInt(3));
				orderVO.setTotalAmount(rs.getInt(4));
				orderVO.setTotalQuantity(rs.getInt(5));
				orderVO.setCancelledAt(rs.getTimestamp(6));
				orderVO.setCreatedAt(rs.getTimestamp(7));
				orderVO.setUpdatedAt(rs.getTimestamp(8));
			}
		} catch (SQLException se) {
			se.printStackTrace();
		} finally {
			try {
				if(rs != null) rs.close();
			} catch (SQLException se) {
				se.printStackTrace();
			}
		}
		return orderVO;
	}

	@Override
	public List<OrderVO> getAll() {
		List<OrderVO> list = new ArrayList<OrderVO>();
		OrderVO orderVO = null;
		try (Connection con = ds.getConnection();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(GET_ALL_STMT)) {
		
			while (rs.next()) {
				orderVO = new OrderVO();
				orderVO.setOrderId(rs.getInt(1));
				orderVO.setOrderStatus(rs.getString(2));
				orderVO.setMemberId(rs.getInt(3));
				orderVO.setTotalAmount(rs.getInt(4));
				orderVO.setTotalQuantity(rs.getInt(5));
				orderVO.setCancelledAt(rs.getTimestamp(6));
				orderVO.setCreatedAt(rs.getTimestamp(7));
				orderVO.setUpdatedAt(rs.getTimestamp(8));
				
				list.add(orderVO);
			}
		} catch (SQLException se) {
			se.printStackTrace();
		}
		return list;
	}
}