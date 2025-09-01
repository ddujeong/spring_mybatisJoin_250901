<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2> 회원 정보</h2>
	<hr>
		${userDto.userid} / ${userDto.username } / ${userDto.userInfo.useraddr } / ${userDto.userInfo.userphone }  <br>
</body>
</html>