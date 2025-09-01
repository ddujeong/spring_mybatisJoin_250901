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
	<h2>모든 회원의 주문 리스트</h2>
	<hr>
	<c:forEach items="${allUserOrders}" var="userDto">
	<h3>고객 아이디 : ${userDto.userid} <br>
	고객 이름 :  ${userDto.username} <br></h3>
	<table border="1">
		<tr>
			<th>주문번호</th>
			<th>제품이름</th>
		</tr>
		<c:forEach items="${userDto.orderDtos}" var="orderList">
			<tr>
				<td>${orderList.orderid}</td>
				<td>${orderList.ordername}</td>
			</tr>
		</c:forEach>
	</table>
	<hr>
	</c:forEach>
</body>
</html>