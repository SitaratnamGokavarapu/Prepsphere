package com.prepsphere.model;

import java.sql.Date;

public class Application {

	private int applicationId;
	private int userId;
	private int companyId;
	private String roleApplied;
	private Date applicationDate;
	private String status;

	public Application() {
	}

	public int getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(int applicationId) {
		this.applicationId = applicationId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getCompanyId() {
		return companyId;
	}

	public void setCompanyId(int companyId) {
		this.companyId = companyId;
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