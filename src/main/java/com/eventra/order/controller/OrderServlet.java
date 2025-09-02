package com.eventra.order.controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import com.eventra.order.model.OrderService;
import com.eventra.order.model.OrderVO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/order/order.do")
public class OrderServlet extends HttpServlet {

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");

		if ("getOne_For_Display".equals(action)) { // 來自select_page.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			/*************************** 1.接收請求參數 - 輸入格式的錯誤處理 **********************/
			String str = req.getParameter("orderId");
			if (str == null || (str.trim()).length() == 0) {
				errorMsgs.add("請輸入訂單編號");
			}
			// Send the user back to the form, if there were errors
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/order/select_page.jsp");
				failureView.forward(req, res);
				return;// 程式中斷
			}

			Integer orderId = null;
			try {
				orderId = Integer.valueOf(str);
			} catch (Exception e) {
				errorMsgs.add("訂單編號格式不正確");
			}
			// Send the user back to the form, if there were errors
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/order/select_page.jsp");
				failureView.forward(req, res);
				return;// 程式中斷
			}

			/*************************** 2.開始查詢資料 *****************************************/
			OrderService orderSvc = new OrderService();
			OrderVO orderVO = orderSvc.getOneOrder(orderId);
			if (orderVO == null) {
				errorMsgs.add("查無資料");
			}
			// Send the user back to the form, if there were errors
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/order/select_page.jsp");
				failureView.forward(req, res);
				return;// 程式中斷
			}

			/*************************** 3.查詢完成,準備轉交(Send the Success view) *************/
			req.setAttribute("orderVO", orderVO); // 資料庫取出的empVO物件,存入req
			String url = "/order/listOneOrder.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url); // 成功轉交 listOneEmp.jsp
			successView.forward(req, res);
			return;
		}

		if ("getOne_For_Update".equals(action)) { // 來自listAllEmp.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			/*************************** 1.接收請求參數 ****************************************/
			Integer orderId = Integer.valueOf(req.getParameter("orderId"));

			/*************************** 2.開始查詢資料 ****************************************/
			OrderService orderSvc = new OrderService();
			OrderVO orderVO = orderSvc.getOneOrder(orderId);

			/*************************** 3.查詢完成,準備轉交(Send the Success view) ************/
			req.setAttribute("orderVO", orderVO); // 資料庫取出的empVO物件,存入req
			String url = "/order/update_order_input.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);// 成功轉交 update_emp_input.jsp
			successView.forward(req, res);
			return;
		}

		if ("update".equals(action)) { // 來自update_emp_input.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);

			/*************************** 1.接收請求參數 - 輸入格式的錯誤處理 **********************/
			Integer orderId = null;
			String orderStatus = null;
			Integer memberId = null;
			Integer totalAmount = null;
			Integer totalQuantity = null;
			Timestamp cancelledAt = null;
			Timestamp createdAt = null;
			Timestamp updatedAt = null;

			orderId = Integer.valueOf(req.getParameter("orderId").trim());
			orderStatus = req.getParameter("orderStatus"); // 用 select 應該是不會有錯
			memberId = Integer.valueOf(req.getParameter("memberId").trim());

			if (req.getParameter("totalAmount") != null) {
				if (req.getParameter("totalAmount").trim().length() != 0) {
					try {
						totalAmount = Integer.valueOf(req.getParameter("totalAmount").trim());
					} catch (NumberFormatException e) {
						errorMsgs.add("訂單總金額請輸入正整數");
					}
				} else errorMsgs.add("訂單總金額請勿輸入空格");
			} else errorMsgs.add("請輸入訂單總金額");

			if (req.getParameter("totalQuantity") != null) {
				if (req.getParameter("totalQuantity").trim().length() != 0) {
					try {
						totalQuantity = Integer.valueOf(req.getParameter("totalQuantity").trim());
					} catch (NumberFormatException e) {
						errorMsgs.add("訂單總數量請輸入正整數");
					}
				} else errorMsgs.add("訂單總數量請勿輸入空格");
			} else errorMsgs.add("請輸入訂單總數量");

			if (req.getParameter("cancelledAt") != null) {
				if(!"null".equals(req.getParameter("cancelledAt").trim())) {
					try {
						cancelledAt = Timestamp.valueOf(req.getParameter("cancelledAt"));
					} catch (IllegalArgumentException e) {
						errorMsgs.add("訂單取消時間格式不符: yyyy-mm-dd hh:mm:ss[.f...]");
					}
				}
			}
			
			if (req.getParameter("createdAt") != null) {
				try {
					createdAt = Timestamp.valueOf(req.getParameter("createdAt"));
				} catch (IllegalArgumentException e) {
					errorMsgs.add("訂單創建時間格式不符: yyyy-mm-dd hh:mm:ss[.f...]");
				}
			} else errorMsgs.add("訂單創建時間請勿留空");
			
			if (req.getParameter("updatedAt") != null) {
				try {
					updatedAt = Timestamp.valueOf(req.getParameter("updatedAt"));
				} catch (IllegalArgumentException e) {
					errorMsgs.add("訂單更新時間格式不符: yyyy-mm-dd hh:mm:ss[.f...]");
				}
			} else errorMsgs.add("訂單更新時間請勿留空");

			OrderVO orderVO = new OrderVO();
			orderVO.setOrderId(orderId);
			orderVO.setOrderStatus(orderStatus);
			orderVO.setMemberId(memberId);
			orderVO.setTotalAmount(totalAmount);
			orderVO.setTotalQuantity(totalQuantity);
			orderVO.setCancelledAt(cancelledAt);
			orderVO.setCreatedAt(createdAt);
			orderVO.setUpdatedAt(updatedAt);

			// Send the use back to the form, if there were errors
			if (!errorMsgs.isEmpty()) {
				req.setAttribute("orderVO", orderVO); // 含有輸入格式錯誤的empVO物件,也存入req
				RequestDispatcher failureView = req.getRequestDispatcher("/order/update_order_input.jsp");
				failureView.forward(req, res);
				return; // 程式中斷
			}

			/*************************** 2.開始修改資料 *****************************************/
			OrderService orderSvc = new OrderService();
			orderSvc.updateOrder(orderId, orderStatus, memberId, totalAmount, totalQuantity, cancelledAt, createdAt,
					updatedAt);

			/*************************** 3.修改完成,準備轉交(Send the Success view) *************/
			req.setAttribute("orderVO", orderVO); // 資料庫update成功後,正確的的empVO物件,存入req
			String url = "/order/listOneOrder.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url); // 修改成功後,轉交listOneEmp.jsp
			successView.forward(req, res);
			return;
		}

		if ("insert".equals(action))

		{ // 來自addEmp.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			/*********************** 1.接收請求參數 - 輸入格式的錯誤處理 *************************/
			String orderStatus = null;
			Integer memberId = null;
			Integer totalAmount = null;
			Integer totalQuantity = null;
			Timestamp createdAt = null;
			
			orderStatus = req.getParameter("orderStatus");
			memberId = Integer.valueOf(req.getParameter("memberId"));

			if (req.getParameter("totalAmount") != null) {
				if (req.getParameter("totalAmount").trim().length() != 0) {
					try {
						totalAmount = Integer.valueOf(req.getParameter("totalAmount").trim());
					} catch (NumberFormatException e) {
						errorMsgs.add("訂單總金額請輸入正整數");
					}
				} else errorMsgs.add("訂單總金額請勿輸入空格");
			} else errorMsgs.add("請輸入訂單總金額");

			if (req.getParameter("totalQuantity") != null) {
				if (req.getParameter("totalQuantity").trim().length() != 0) {
					try {
						totalQuantity = Integer.valueOf(req.getParameter("totalQuantity").trim());
					} catch (NumberFormatException e) {
						errorMsgs.add("訂單總數量請輸入正整數");
					}
				} else errorMsgs.add("訂單總數量請勿輸入空格");
			} else errorMsgs.add("請輸入訂單總數量");

			if (req.getParameter("createdAt") != null) {
				try {
					createdAt = Timestamp.valueOf(req.getParameter("createdAt"));
				} catch (IllegalArgumentException e) {
					errorMsgs.add("訂單創建時間格式不符: yyyy-mm-dd hh:mm:ss[.f...]");
				}
			} else errorMsgs.add("訂單創建時間請勿留空");

			OrderVO orderVO = new OrderVO();
			orderVO.setOrderStatus(orderStatus);
			orderVO.setMemberId(memberId);
			orderVO.setTotalAmount(totalAmount);
			orderVO.setTotalQuantity(totalQuantity);
			orderVO.setCreatedAt(createdAt);

			if (!errorMsgs.isEmpty()) {
				req.setAttribute("orderVO", orderVO);
				RequestDispatcher failureView = req.getRequestDispatcher("/order/addOrder.jsp");
				failureView.forward(req, res);
				return;
			}

			/*************************** 2.開始新增資料 ***************************************/
			OrderService orderSvc = new OrderService();
			orderSvc.addOrder(orderStatus, memberId, totalAmount, totalQuantity, createdAt);

			/*************************** 3.新增完成,準備轉交(Send the Success view) ***********/
			req.setAttribute("orderVO", orderVO);
			RequestDispatcher successView = req.getRequestDispatcher("/order/listAllOrder.jsp");
			successView.forward(req, res);
			return;
		}

		// 因為 order 有約束 by order_item 我先 drop foreign key
		if ("delete".equals(action)) {
			// 錯誤處理
			Integer orderId = Integer.valueOf(req.getParameter("orderId"));

			OrderService orderSvc = new OrderService();
			orderSvc.deleteOrder(orderId);

			// 錯誤處理 => 更動 => show頁面
			RequestDispatcher successView = req.getRequestDispatcher("/order/listAllOrder.jsp");
			successView.forward(req, res);
			return;
		}
	}
}
