package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/delete")
public class DeleteProductServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		HttpSession session =req.getSession();
		if(session==null) {
			req.getRequestDispatcher("AdminLogin.html").forward(req, res);
		}
		else
		{
			int rc = new DeleteProductDAO().deleteProduct(req.getParameter("pcode"));
			if(rc>0) {
				req.setAttribute("msg", "Product Deleted...");
				req.getRequestDispatcher("DeleteProduct.jsp").forward(req, res);
			}else {
				throw new RuntimeException("Product Not Deleted");
			}
		}
	}
}
