package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddProductDAO {
	public int insertProductData(ProductBean bean) throws Exception 
	{
		int rc = 0;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("insert into product values(?,?,?,?,?)");
			pstm.setString(1, bean.getPcode());
			pstm.setString(2, bean.getPname());
			pstm.setString(3, bean.getPcom());
			pstm.setDouble(4, bean.getPrice());
			pstm.setInt(5, bean.getQty());
			rc = pstm.executeUpdate();
		}
		catch(Exception e)
		{
//			e.printStackTrace();
			throw e;
		}
		
		return rc;
	}
}
