package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDAO {
	
	public CustomerBean checkCustomerLogin(String uname,String pword) {
		System.out.println(uname+" DAO "+pword);
		CustomerBean bean = null;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("select * from customer where uname = ? and pword=?");
			pstm.setString(1, uname);
			pstm.setString(2, pword);
			ResultSet rs = pstm.executeQuery();

			System.out.println(rs);
			if(rs.next()) {
				bean = new CustomerBean();
				System.out.println(rs.getString("uname"));
				bean.setUname(rs.getString(1));
				bean.setPword(rs.getString(2));
				bean.setFname(rs.getString(3));
				bean.setLname(rs.getString(4));
				bean.setAddress(rs.getString(5));
				bean.setMail(rs.getString(6));
				bean.setPhone(rs.getString(7));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return bean;
	}
}
