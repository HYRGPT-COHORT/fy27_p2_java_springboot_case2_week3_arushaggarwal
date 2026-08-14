package com.deloitte.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.deloitte.client.issueClient;
import com.deloitte.entity.Project;
import com.deloitte.exception.ResourceNotFoundException;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectService {
	private final ProjectRepository projectRepository;
	private final issueClient issueClient;

	public ProjectService(ProjectRepository projectRepository,issueClient issueClient) {
	    this.projectRepository = projectRepository;
	    this.issueClient = issueClient;
	}

	public List<Project> getAllProjects() {
	    return projectRepository.findAll();
	}

	public Project createProject(Project project) {
	    return projectRepository.save(project);
	}

	public Project getProjectById(Long projectId) {
	    return projectRepository.findById(projectId).orElseThrow(()->new ResourceNotFoundException("Project not found by id "+projectId));
	}

	public Optional<Project> getProjectByName(String projectName) {
	    return projectRepository.findByProjectName(projectName);
	}

	public List<Project> getProjectsByOwner(Long ownerId) {
	    return projectRepository.findByOwnerId(ownerId);
	}

	public Optional<Project> updateProject(Long projectId, Project project) {

	    Optional<Project> existing = projectRepository.findById(projectId);

	    if (existing.isPresent()) {
	        Project p = existing.get();
	        p.setProjectName(project.getProjectName());
	        p.setDescription(project.getDescription());
	        p.setOwnerId(project.getOwnerId());

	        return Optional.of(projectRepository.save(p));
	    }

	    return Optional.empty();
	}

	public boolean deleteProject(Long projectId) {

	    if (projectRepository.existsById(projectId)) {
	        projectRepository.deleteById(projectId);
	        return true;
	    }

	    return false;
	}
	
	public List getIssuesByProjectId(Long projectId) { 
		return issueClient.getIssuesByProject(projectId); 
	}

	public List getIssuesByProjectName(String projectName) {

		Optional<Project> project = projectRepository.findByProjectName(projectName);

		if (project.isPresent()) {
			return issueClient.getIssuesByProject(project.get().getProjectId());
		}

		return List.of();
	}
}
