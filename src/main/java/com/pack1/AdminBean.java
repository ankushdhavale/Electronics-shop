package com.pack1;

import java.io.Serializable;

public class AdminBean implements Serializable{
	private String auname,apwd,afname,alname,aaddress,amail,aphone;

	public AdminBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getAuname() {
		return auname;
	}

	public void setAuname(String auname) {
		this.auname = auname;
	}

	public String getApwd() {
		return apwd;
	}

	public void setApwd(String apwd) {
		this.apwd = apwd;
	}

	public String getAfname() {
		return afname;
	}

	public void setAfname(String afname) {
		this.afname = afname;
	}

	public String getAlname() {
		return alname;
	}

	public void setAlname(String alname) {
		this.alname = alname;
	}

	public String getAaddress() {
		return aaddress;
	}

	public void setAaddress(String aaddress) {
		this.aaddress = aaddress;
	}

	public String getAmail() {
		return amail;
	}

	public void setAmail(String amail) {
		this.amail = amail;
	}

	public String getAphone() {
		return aphone;
	}

	public void setAphone(String aphone) {
		this.aphone = aphone;
	}
	
	
}
