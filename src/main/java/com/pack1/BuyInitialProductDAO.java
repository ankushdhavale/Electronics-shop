package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BuyInitialProductDAO {
	public int buyInitialProduct(String pcode,int qty)
	{
		int rc = 0;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("update product set PQTY = PQTY - ? where pcode = ? and pqty > 0");
			pstm.setInt(1, qty);
			pstm.setString(2, pcode);
			rc = pstm.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return rc;
	}
}
