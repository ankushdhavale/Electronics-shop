package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerRegisterDAO {
	public int insertCustomerRegister(CustomerBean bean) 
	{
		int rc = 0;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("insert into customer values(?,?,?,?,?,?,?)");
			pstm.setString(1, bean.getUname());
			pstm.setString(2, bean.getPword());
			pstm.setString(3, bean.getFname());
			pstm.setString(4, bean.getLname());
			pstm.setString(5, bean.getAddress());
			pstm.setString(6, bean.getMail());
			pstm.setString(7, bean.getPhone());
			rc = pstm.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return rc;
	}

}
