package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProductServletDAO {
	public int updateBuyProduct(int qty) {
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("update product set = pqty - ? where pcode = ?");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return 1;
	}
}
