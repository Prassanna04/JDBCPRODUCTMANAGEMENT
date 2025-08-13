package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class productentity {
	@Id
	private int productid;
	private String productname;
	private int productamount;
	public int getProductid() {
		return productid;
	}
	public void setProductid(int productid) {
		this.productid = productid;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public int getProductamount() {
		return productamount;
	}
	public void setProductamount(int productamount) {
		this.productamount = productamount;
	}
	public productentity(int productid, String productname, int productamount) {
		super();
		this.productid = productid;
		this.productname = productname;
		this.productamount = productamount;
	}
	public productentity() {
		super();
		// TODO Auto-generated constructor stub
	}

}
