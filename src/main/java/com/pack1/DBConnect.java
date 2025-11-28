package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
	private static Connection con = null;
	
	static {
		try {
			Class.forName(DBInfo.Driver);
			con = DriverManager.getConnection(DBInfo.DbUrl,DBInfo.DbUname,DBInfo.DbUPwd);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static Connection connect() {
		return con;
	}
}
