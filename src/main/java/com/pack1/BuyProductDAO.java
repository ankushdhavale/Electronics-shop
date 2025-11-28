package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BuyProductDAO {
	public ProductBean buyProduct(String pcode) {
		ProductBean bean = new ProductBean();
		try {
			Connection con = DBConnect.connect();
		 	PreparedStatement pstm = con.prepareStatement("select * from product where pcode = ?");
		 	pstm.setString(1, pcode);
		 	ResultSet rs = pstm.executeQuery();
		 	if(rs.next()) {
		 		bean.setPcode(rs.getString(1));
		 		bean.setPname(rs.getString(2));
		 		bean.setPcom(rs.getString(3));
		 		bean.setPrice(rs.getDouble(4));
		 		bean.setQty(rs.getInt(5));
		 	}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return bean;
	}
}
