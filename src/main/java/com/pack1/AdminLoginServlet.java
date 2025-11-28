package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/alogin")
public class AdminLoginServlet extends HttpServlet{
	 
	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		
		String uname = req.getParameter("uname");
		String pass = req.getParameter("password");
		
		AdminBean bean = new AdminLoginDAO().checkAdminLogin(uname, pass);
		
		System.out.println(bean);
		if(bean==null) {
			req.getRequestDispatcher("AdminLogin.html").forward(req, res);
		}else {
			HttpSession session =  req.getSession();
			session.setAttribute("AdminBean", bean);
			req.getRequestDispatcher("AdminHome.jsp").forward(req, res);
		}
	}
}
