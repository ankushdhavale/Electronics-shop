package com.pack1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/buyproduct")
public class BuyInitialProductServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		int qty = Integer.parseInt(req.getParameter("pqty"));
		String pcode = req.getParameter("pcode");
		double price = Double.parseDouble(req.getParameter("pprice"));
		System.out.println(qty);
		System.out.println(pcode);
		
		HttpSession session = req.getSession();
		
		if(session==null) 
		{
			session.setAttribute("msg","Order Field....");
			req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
		}
		else 
		{
			int rc = new BuyInitialProductDAO().buyInitialProduct(pcode, qty);
			if(rc>0)
			{
				req.setAttribute("qty", qty);
				req.setAttribute("price", price);
				req.getRequestDispatcher("OrderConfirmed.jsp").forward(req, res);
			}else {
				session.setAttribute("mgf","Order Feild....");
				req.getRequestDispatcher("BuyProduct.jsp").forward(req, res);
			}
		}
	}
}
