<%@page import="com.pack1.CustomerBean"%>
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
				CustomerBean bean =(CustomerBean) session.getAttribute("CustomerBean");
				out.println("Login Sucssefully Mr "+bean.getFname());
			%>
			<br>
			<a href="cpview"><button>View Product</button></a><br>
			<a href="clogout"><button>LogOut</button></a><br>
		</h1>
</body>
</html>