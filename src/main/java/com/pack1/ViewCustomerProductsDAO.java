package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewCustomerProductsDAO {
	ArrayList<ProductBean> list = new ArrayList<>();
	public ArrayList<ProductBean> viewProduct(){
		try {
			Connection con = DBConnect.connect();
			PreparedStatement pstm = con.prepareStatement("select * from product");
			ResultSet rs = pstm.executeQuery();
			while(rs.next()) {
				ProductBean bean = new ProductBean();
				bean.setPcode(rs.getString(1));
				bean.setPname(rs.getString(2));
				bean.setPcom(rs.getString(3));
				bean.setPrice(rs.getDouble(4));
				bean.setQty(rs.getInt(5));
				list.add(bean);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return list;
	}
}
