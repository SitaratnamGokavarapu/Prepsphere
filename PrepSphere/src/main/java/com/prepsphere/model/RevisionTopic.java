package com.prepsphere.model;

import java.sql.Date;

public class RevisionTopic {

	private int topicId;
	private int userId;
	private String topicName;
	private String priority;
	private Date targetDate;
	private String status;

	public RevisionTopic() {
	}

	public RevisionTopic(int topicId, int userId, String topicName, String priority, Date targetDate, String status) {
		this.topicId = topicId;
		this.userId = userId;
		this.topicName = topicName;
		this.priority = priority;
		this.targetDate = targetDate;
		this.status = status;
	}

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getTopicName() {
		return topicName;
	}

	public void setTopicName(String topicName) {
		this.topicName = topicName;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Date getTargetDate() {
		return targetDate;
	}

	public void setTargetDate(Date targetDate) {
		this.targetDate = targetDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}