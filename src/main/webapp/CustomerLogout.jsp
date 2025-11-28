<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
		<h1>
			<%
				session.invalidate();
				out.println("Customer Logout Sucssesfully...");
			%>
		</h1>
		<a href="index.html"><button>Go to Home Page</button></a>
</body>
</html>