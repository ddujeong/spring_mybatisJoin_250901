<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>모든 회원 주문 리스트 </title>
</head>
<body>
	<h2>모든 회원 주문 리스트</h2>
	<form action="userInfo2">
		<input type="text" name="userid">
		<input type="submit" value="검색">
	</form>
	<form action="userOrderList">
		<input type="text" name="userid">
		<input type="submit" value="검색">
	</form>
	<hr>
	<b>주문번호 / 회원이름 / 주문목록</b><br>
	<c:forEach items="${orderList }" var="order">
	${order.orderid} / ${order.userid} / ${order.ordername } <br>
	</c:forEach>	

</body>
</html>