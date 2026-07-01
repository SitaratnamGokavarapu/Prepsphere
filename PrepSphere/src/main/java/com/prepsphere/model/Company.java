package com.prepsphere.model;

public class Company {
	private int companyId;
	private String companyName;
	private String location;
	private double packageLpa;

	public Company() {

	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getPackageLpa() {
		return packageLpa;
	}

	public void setPackageLpa(double packageLpa) {
		this.packageLpa = packageLpa;
	}
}
