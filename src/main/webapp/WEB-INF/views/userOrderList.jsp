<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>${userOrder.userid}회원의 주문 리스트</h2>
	<hr>
	<b>주문번호 / 회원이름 </b><br>
	${userOrder.userid} / ${userOrder.username} <br>
	<hr>
	<c:forEach items="${userOrder.orderDtos}" var="orderList">
	 ${orderList.orderid} / ${orderList.ordername}<br>
	</c:forEach>	
</body>
</html>