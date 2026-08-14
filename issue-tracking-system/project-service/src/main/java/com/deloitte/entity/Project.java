package com.deloitte.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "projects")
public class Project {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long projectId;
	
	@NotBlank(message = "Project name is required")
	private String projectName;
	@NotBlank(message = "Description is required")
	private String description;
	@NotNull(message = "Owner id is required")
	private Long ownerId;

	public Project() {
	}

	public Long getProjectId() {
	    return projectId;
	}

	public void setProjectId(Long projectId) {
	    this.projectId = projectId;
	}

	public String getProjectName() {
	    return projectName;
	}

	public void setProjectName(String projectName) {
	    this.projectName = projectName;
	}

	public String getDescription() {
	    return description;
	}

	public void setDescription(String description) {
	    this.description = description;
	}

	public Long getOwnerId() {
	    return ownerId;
	}

	public void setOwnerId(Long ownerId) {
	    this.ownerId = ownerId;
	}
}
