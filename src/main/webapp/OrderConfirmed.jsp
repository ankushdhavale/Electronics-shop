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
				CustomerBean bean = (CustomerBean) session.getAttribute("CustomerBean");
				double pprice = (double) request.getAttribute("price");
				int qty = (int) request.getAttribute("qty");
				double totalCharged = pprice*qty;
				out.println("Hello : "+bean.getFname()+"<br>");
				out.println("You Have Charged Amount : "+ totalCharged+"<br>");
				out.println("You order is placed successfully!!!<br>");
			%>
			<a href="ViewCustomerProduct.jsp"><button>Go to Product Page</button></a>
			<a href="clogout"><button>Logout</button></a>
		</h1>	
</body>
</html>