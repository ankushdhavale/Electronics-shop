<%@page import="com.pack1.AdminBean"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.pack1.ProductBean"%>
<%@page import="java.util.ArrayList"%>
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
				ArrayList<ProductBean> list = (ArrayList<ProductBean>) session.getAttribute("productBeanList");
				Iterator<ProductBean> i = list.iterator();
				out.println("<i>Hello "+abean.getAfname()+" These are your product details..</i><br><br>");
				if(list.size()==0){
					out.println("Product Inventory is empty");
				}else{
					while(i.hasNext()){
						ProductBean bean = i.next();
						out.println(bean.getPcode()+" "+bean.getPname()+" "+bean.getPcom()+" "+bean.getPrice()+" "+bean.getQty()+" "
						+"<a href='edit?pcode="+bean.getPcode()+"'><button>Edit</button></a>"+" "
						+"<a href='delete?pcode="+bean.getPcode()+"'><button>Delete</button></a>"+"<br><br>");
					}
				}
			%>
			<br>
			<a href="logout"><button>Logout</button></a><br>
			<a href="AddProduct.jsp"><button>Back</button></a>
		</h1>
</body>
</html>