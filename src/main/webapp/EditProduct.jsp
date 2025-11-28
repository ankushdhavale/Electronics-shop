<%@page import="com.pack1.ProductBean"%>
<%@page import="java.util.ArrayList"%>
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
				AdminBean abean = (AdminBean) session.getAttribute("AdminBean");
				ProductBean pb = (ProductBean) request.getAttribute("pbitem");
				out.println("Hello "+abean.getAfname()+" please edit");
			%>
			<form action="update"  method="post">
				Product Price <input type="text"  name = "pprice" value="<%=pb.getPrice()%>"/><br>
				Product Quantity <input type="text" name="pqty" value="<%=pb.getQty()%>"/><br>
				<input type="hidden" name = "pcode" value="<%=pb.getPcode() %>"/><br>
				<input type="submit" value="Update"/> 
			</form>
		</h1>
</body>
</html>