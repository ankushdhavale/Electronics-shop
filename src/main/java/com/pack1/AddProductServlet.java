package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/addp")
public class AddProductServlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException 
	{
		try {
			HttpSession session = req.getSession(false);
			if(session==null) {
				req.getRequestDispatcher("AdminLogin.html").forward(req, res);
			}else {
				ProductBean bean = new ProductBean();
				bean.setPcode(req.getParameter("pcode"));
				bean.setPname(req.getParameter("pname"));
				bean.setPcom(req.getParameter("pcom"));
				bean.setPrice(Integer.parseInt(req.getParameter("pprice")));
				bean.setQty(Integer.parseInt(req.getParameter("pqty")));
				
				int rc = new AddProductDAO().insertProductData(bean);
				System.out.println("row count : "+rc);
				if(rc>0) {
					req.setAttribute("msg","Product Added to Inventory");
					req.getRequestDispatcher("AddProduct.jsp").forward(req, res);
				}
//				else {
//					throw new RuntimeException("Product Inventory Not Updated...");
//				}
			}
		}
		catch(Exception e) {
			req.setAttribute("msg", "Duplicate product Id are not allowed");
			req.getRequestDispatcher("Error.jsp").forward(req, res);
		}
	}
}
