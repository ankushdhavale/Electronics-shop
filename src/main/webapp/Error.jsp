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
	<center><h1>
		<%
			String msg = (String) request.getAttribute("msg");
			//out.println(msg);
			response.sendError(404,msg);
		%>
		<%=msg %><br>
		<a href="AddProduct.html"><button>Add Product</button></a><br>
		<a href="view"><button>View</button></a><br>
		<a href="clogout"><button>Logout</button></a><br>
	</h1>
</body>
</html>