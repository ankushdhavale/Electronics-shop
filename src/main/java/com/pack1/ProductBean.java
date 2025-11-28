package com.pack1;

import java.io.Serializable;

public class ProductBean implements Serializable{
	
	private String pcode;
	private String pname;
	private String pcom;
	private double price;
	private int qty;
	
	
	public String getPcode() {
		return pcode;
	}

	public void setPcode(String pcode) {
		this.pcode = pcode;
	}



	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public String getPcom() {
		return pcom;
	}

	public void setPcom(String pcom) {
		this.pcom = pcom;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public ProductBean() {
		super();
		// TODO Auto-generated constructor stub
	}	
}
