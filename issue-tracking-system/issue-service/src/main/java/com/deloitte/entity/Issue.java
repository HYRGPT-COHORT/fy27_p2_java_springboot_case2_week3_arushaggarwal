package com.deloitte.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Entity
@Table(name = "issues")
public class Issue {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long issueId;
	@NotBlank(message = "Title is required")
	private String title;
	@NotBlank(message = "Description is required")
	private String description;
	@NotBlank(message = "Status is required")
	private String status;
	@NotNull(message = "Project id is required")
	private Long projectId;
	@NotNull(message = "Owner id is required")
	private Long ownerId;
	@NotNull(message = "Assignee id is required")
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
