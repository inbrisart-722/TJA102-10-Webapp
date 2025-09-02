package com.eventra.order.model;

import java.sql.Timestamp;
import java.util.List;

public class OrderService {

	private OrderDAO_interface dao;

	public OrderService() {
		dao = new OrderDAO();
	}

	public OrderVO addOrder(String orderStatus, Integer memberId, Integer totalAmount
			, Integer totalQuantity, Timestamp createdAt) {
		OrderVO orderVO = new OrderVO();
		orderVO.setOrderStatus(orderStatus);
		orderVO.setMemberId(memberId);
		orderVO.setTotalAmount(totalAmount);
		orderVO.setTotalQuantity(totalQuantity);
		orderVO.setCreatedAt(createdAt);
		
		dao.insert(orderVO);
		
		return orderVO;
	}

	public OrderVO updateOrder(Integer orderId, String orderStatus, Integer memberId, Integer totalAmount
			, Integer totalQuantity, Timestamp cancelledAt, Timestamp createdAt, Timestamp updatedAt) {
		OrderVO orderVO = new OrderVO();
		orderVO.setOrderId(orderId);
		orderVO.setOrderStatus(orderStatus);
		orderVO.setMemberId(memberId);
		orderVO.setTotalAmount(totalAmount);
		orderVO.setTotalQuantity(totalQuantity);
		orderVO.setCancelledAt(cancelledAt);
		orderVO.setCreatedAt(createdAt);
		orderVO.setUpdatedAt(updatedAt);

		dao.update(orderVO);
		
		return orderVO;
	}

	public void deleteOrder(Integer orderId) {
		dao.delete(orderId);
	}

	public OrderVO getOneOrder(Integer orderId) {
		return dao.findByPrimaryKey(orderId);
	}

	public List<OrderVO> getAll() {
		return dao.getAll();
	}
}
