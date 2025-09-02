<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.eventra.order.model.*"%>
<%@ page import="java.sql.*"%>
<%@ page import="java.lang.*"%>

<%
// 見com.emp.controller.EmpServlet.java第237行存入req的empVO物件 (此為輸入格式有錯誤時的empVO物件)
// 第一次進來會是 null
OrderVO orderVO = (OrderVO) request.getAttribute("orderVO");
%>
--<%=orderVO == null%>--${orderVO.memberId}--
<!-- line 100 -->
<html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1" />
<title>訂單資料新增 - addOrder.jsp</title>

<style>
table#table-1 {
	background-color: #CCCCFF;
	border: 2px solid black;
	text-align: center;
}

table#table-1 h4 {
	color: red;
	display: block;
	margin-bottom: 1px;
}

h4 {
	color: blue;
	display: inline;
}
</style>

<style>
table {
	width: 450px;
	background-color: white;
	margin-top: 1px;
	margin-bottom: 1px;
}

table, th, td {
	border: 0px solid #CCCCFF;
}

th, td {
	padding: 1px;
}
</style>

</head>
<body bgcolor='white'>

	<table id="table-1">
		<tr>
			<td>
				<h3>訂單資料新增 - addOrder.jsp</h3>
			</td>
			<td>
				<h4>
					<a href="select_page.jsp"><img src="images/tomcat.png"
						width="100" height="100" border="0">回首頁</a>
				</h4>
			</td>
		</tr>
	</table>

	<h3>資料新增:</h3>

	<%-- 錯誤表列 --%>
	<c:if test="${not empty errorMsgs}">
		<font style="color: red">請修正以下錯誤:</font>
		<ul>
			<c:forEach var="message" items="${errorMsgs}">
				<li style="color: red">${message}</li>
			</c:forEach>
		</ul>
	</c:if>

	<FORM METHOD="post"
		ACTION="${pageContext.request.contextPath}/order/order.do"
		name="form1">
		<table>

			<%
			String timeStr;
			if (orderVO == null || orderVO.getCreatedAt() == null) {
				timeStr = new Timestamp(System.currentTimeMillis()).toString();
			} else
				timeStr = orderVO.getCreatedAt().toString();
			%>

			<tr>
				<td>訂單狀態:</td>
				<td><select name="orderStatus">
						<option value="已付款"
							<c:if test="${orderVO == null || orderVO.orderStatus == '已付款'}">selected</c:if>>已付款</option>
						<option value="已退款"
							<c:if test="${orderVO != null && orderVO.orderStatus == '已退款'}">selected</c:if>>已退款</option>
				</select></td>
			</tr>
			<jsp:useBean id="memberSvc" scope="page"
				class="com.eventra.member.model.MemberService" />
			<tr>
				<td>會員ID:<font color=red><b>*</b></font></td>
				<td><select size="1" name="memberId">
						<c:forEach var="memberVO" items="${memberSvc.all}">
							<option value="${memberVO.memberId}"
								${(orderVO.memberId==memberVO.memberId)? 'selected':'' }>${memberVO.memberId}
						</c:forEach>
				</select></td>
			</tr>
			<tr>
				<td>訂單總金額:</td>
				<td><input name="totalAmount" type="text"
					value="<%=(orderVO == null) ? "100" : orderVO.getTotalAmount()%>"></td>
			</tr>
			<tr>
				<td>訂單總數量:</td>
				<td><input type="TEXT" name="totalQuantity"
					value="<%=(orderVO == null) ? "1" : orderVO.getTotalQuantity()%>"
					size="45" /></td>
			</tr>
			<tr>
				<td>訂單日期:</td>
				<td><input name="createdAt" type="text" value="<%=timeStr%>"></td>
			</tr>

		</table>
		<br> <input type="hidden" name="action" value="insert"> <input
			type="submit" value="送出新增">
	</FORM>

</body>



<!-- =========================================以下為 datetimepicker 之相關設定========================================== -->

</html>