package com.pack1;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/register")
public class CustomerRegisterServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		CustomerBean bean = new CustomerBean();
		bean.setUname(req.getParameter("uname"));
		bean.setPword(req.getParameter("pass"));
		bean.setFname(req.getParameter("fname"));
		bean.setLname(req.getParameter("lname"));
		bean.setAddress(req.getParameter("address"));
		bean.setMail(req.getParameter("mail"));
		bean.setPhone(req.getParameter("mobile"));
		
		int rc = new CustomerRegisterDAO().insertCustomerRegister(bean);;
		if(rc>0) {
			req.getRequestDispatcher("CustomerLogin.html").forward(req, res);;
		}else {
			throw new RuntimeException("Data Not Inserted");
		}
	}
}
