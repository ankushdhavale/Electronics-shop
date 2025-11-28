package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProductDAO {
	public int upadateProduct(ProductBean pb) {
		int rc = 0;
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("Update product set pprice = ?,pqty=? where pcode=?");
			pstm.setDouble(1, pb.getPrice());
			pstm.setInt(2, pb.getQty());
			pstm.setString(3, pb.getPcode());
			rc = pstm.executeUpdate();
		}
		catch(Exception e) {
			e.printStackTrace();;
		}
		return rc;
	}
}
