<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.eventra.order.model.*"%>
<%-- 此頁暫練習採用 Script 的寫法取值 --%>

<%
  OrderVO orderVO = (OrderVO) request.getAttribute("orderVO"); //EmpServlet.java(Concroller), 存入req的empVO物件
%>

<html>
<head>
<title>訂單資料 - listOneOrder.jsp</title>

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
	width: 600px;
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
  }
  table, th, td {
    border: 1px solid #CCCCFF;
  }
  th, td {
    padding: 5px;
    text-align: center;
  }
</style>

</head>
<body bgcolor='white'>

<h4>此頁暫練習採用 Script 的寫法取值:</h4>
<table id="table-1">
	<tr><td>
		 <h3>訂單資料 - listOneOrder.jsp</h3>
		 <h4><a href="select_page.jsp"><img src="images/back1.gif" width="100" height="32" border="0">回首頁</a></h4>
	</td></tr>
</table>

<table>
	<tr>
		<th>訂單編號</th>
		<th>訂單狀態</th>
		<th>會員ID</th>
		<th>訂單總金額</th>
		<th>訂單總數量</th>
		<th>訂單取消時間</th>
		<th>訂單建立時間</th>
		<th>訂單更新時間</th>
	</tr>
	<tr>
		<td><%=orderVO.getOrderId()%></td>
		<td><%=orderVO.getOrderStatus()%></td>
		<td><%=orderVO.getMemberId()%></td>
		<td><%=orderVO.getTotalAmount()%></td>
		<td><%=orderVO.getTotalQuantity()%></td>
		<td><%=orderVO.getCancelledAt()%></td>
		<td><%=orderVO.getCreatedAt()%></td>
		<td><%=orderVO.getUpdatedAt()%></td>
	</tr>
</table>

</body>
</html>