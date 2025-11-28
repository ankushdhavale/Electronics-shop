package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/clogin")
public class CustomerLoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException
	{
		String uname = req.getParameter("uname");
		String pass = req.getParameter("password");
		
		System.out.println(uname+" servlet "+pass);
		CustomerBean bean = new CustomerLoginDAO().checkCustomerLogin(uname, pass);
		
		if(bean==null) {
			req.getRequestDispatcher("CustomerLogin.html").forward(req, res);
		}
		else 
		{
			HttpSession session = req.getSession();
			session.setAttribute("CustomerBean", bean);
			
			req.getRequestDispatcher("CustomerHome.jsp").forward(req, res);
		}
	}
}
