package com.deloitte.dto;

public class Issue {
	
	private Long issueId;
	private String title;
	private String description;
	private String status;
	private Long projectId;
	private Long ownerId;
	private Long assigneeId;

	public Issue() {
	}

	public Long getIssueId() {
	    return issueId;
	}

	public void setIssueId(Long issueId) {
	    this.issueId = issueId;
	}

	public String getTitle() {
	    return title;
	}

	public void setTitle(String title) {
	    this.title = title;
	}

	public String getDescription() {
	    return description;
	}

	public void setDescription(String description) {
	    this.description = description;
	}

	public String getStatus() {
	    return status;
	}

	public void setStatus(String status) {
	    this.status = status;
	}

	public Long getProjectId() {
	    return projectId;
	}

	public void setProjectId(Long projectId) {
	    this.projectId = projectId;
	}

	public Long getOwnerId() {
	    return ownerId;
	}

	public void setOwnerId(Long ownerId) {
	    this.ownerId = ownerId;
	}

	public Long getAssigneeId() {
	    return assigneeId;
	}

	public void setAssigneeId(Long assigneeId) {
	    this.assigneeId = assigneeId;
	}

}
