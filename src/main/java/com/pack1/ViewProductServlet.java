package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/view")
public class ViewProductServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		ArrayList<ProductBean> list = new ViewProductDAO().ViewProductData();
		
		HttpSession session = req.getSession(false);
		
		if(session==null) {
			req.getRequestDispatcher("AdminLogin.html").forward(req, res);
		}else {
			if(list==null) {
				req.setAttribute("msg", "Data not found");
				req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
			}else {
				session.setAttribute("productBeanList", list);
				req.getRequestDispatcher("ViewProduct.jsp").forward(req, res);
			}
		}
	}
}
