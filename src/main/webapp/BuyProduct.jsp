<%@page import="com.pack1.ProductBean"%>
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
				ProductBean bean = (ProductBean) session.getAttribute("filterProductBean");
				out.println("Product code : "+bean.getPcode()+"<br>");
				out.println("Product Name : "+bean.getPname()+"<br>");
				out.println("Product Company: "+bean.getPcom()+"<br>");
				out.println("Product  Price: "+bean.getPrice()+"<br>");
				out.println("Product  Quantity: "+bean.getQty()+"<br>");
			%>
			<form action="buyproduct" method="post">
				Product Quantity: <input type="text" name="pqty"/><br>
				<input type="hidden" name="pcode" value="<%=bean.getPcode()%>"/>
				<input type="hidden" name="pprice" value="<%=bean.getPrice()%>"/>
				<input type="submit" value="Buy"/>
			</form>
		</h1>
</body>
</html>