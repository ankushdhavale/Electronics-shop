<%@page import="com.pack1.CustomerBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.pack1.ProductBean"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Products</title>

<style>
body {
	font-family: Arial, sans-serif;
	background: #f3f3f3;
}

.product-container {
	width: 50%;
	margin: auto;
	margin-top: 30px;
	display: grid;
    grid-template-columns: repeat(3, 1fr);
    gap: 20px;
}

.product-box {
	background: white;
	padding: 15px;
	margin: 15px 0;
	border-radius: 8px;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
	font-size: 18px;
}

button {
	margin-left: 20px;
	padding: 10px 25px;
	background-color: blue;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
}

button:hover {
	background-color: darkblue;
}
</style>
</head>

<body>

	<center>
		<h1>Product List</h1>
	</center>

	<div class="product-container">

		<%
		CustomerBean cb = (CustomerBean) session.getAttribute("CustomerBean");
		ArrayList<ProductBean> list = (ArrayList<ProductBean>) session.getAttribute("ProdcutBeanList");

		if (list == null || list.size() == 0) {
		%>
		<h2 style="text-align: center; color: red;">No Products Found.</h2>
		<%
		} else {
		for (ProductBean bean : list) {
		%>

		<div class="product-box">
			<b>Code:</b>
			<%=bean.getPcode()%>
			&nbsp;&nbsp; <b>Name:</b>
			<%=bean.getPname()%>
			&nbsp;&nbsp; <b>Company:</b>
			<%=bean.getPcom()%>
			&nbsp;&nbsp; <b>Price:</b> ₹<%=bean.getPrice()%>
			&nbsp;&nbsp; <b>Qty:</b><%=bean.getQty()%>

			<a href="buy?pcode=<%=bean.getPcode()%>">
				<button>Buy</button>
			</a>
		</div>

		<%
		}
		}
		%>

	</div>

</body>
</html>
