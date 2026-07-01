package com.prepsphere.model;

import java.sql.Date;

public class ApplicationView {

	private int applicationId;
	private String companyName;
	private String roleApplied;
	private Date applicationDate;
	private String status;

	public int getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(int applicationId) {
		this.applicationId = applicationId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getRoleApplied() {
		return roleApplied;
	}

	public void setRoleApplied(String roleApplied) {
		this.roleApplied = roleApplied;
	}

	public Date getApplicationDate() {
		return applicationDate;
	}

	public void setApplicationDate(Date applicationDate) {
		this.applicationDate = applicationDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
