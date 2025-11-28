<%@page import="com.pack1.AdminBean"%>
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
				AdminBean ab = (AdminBean) session.getAttribute("AdminBean");
				String data = (String) request.getAttribute("msg");
				out.println("Hello "+ab.getAfname()+"<br><br>");
				out.println(data+"<br>");
			%>
			
			<a href="AddProduct.html"><button>Add Product</button></a><br>
			<a href="view"><button>View Product</button></a><br>
			<a href="logout"><button>logout</button></a><br>
		</h1>
</body>
</html>