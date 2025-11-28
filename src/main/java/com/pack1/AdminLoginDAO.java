package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginDAO {
	public AdminBean checkAdminLogin(String uname,String pwd) {
		AdminBean bean = null;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("select * from admin where uname = ? and pword = ?");
			pstm.setString(1, uname);
			pstm.setString(2, pwd);
			ResultSet rs = pstm.executeQuery();
			if(rs.next()) {
				bean = new AdminBean();
				bean.setAuname(rs.getString(1));
				bean.setApwd(rs.getString(2));
				bean.setAfname(rs.getString(3));
				bean.setAlname(rs.getString(4));
				bean.setAaddress(rs.getString(5));
				bean.setAmail(rs.getString(6));
				bean.setAphone(rs.getString(7));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
		
	}
}
