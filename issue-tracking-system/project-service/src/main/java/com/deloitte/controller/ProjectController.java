package com.deloitte.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
	private final ProjectService projectService;

	public ProjectController(ProjectService projectService) {
	    this.projectService = projectService;
	}

	@GetMapping
	public ResponseEntity<List<Project>> getAllProjects() {
	    return ResponseEntity.ok(projectService.getAllProjects());
	}

	@PostMapping
	public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {
	    return ResponseEntity.ok(projectService.createProject(project));
	}

	@GetMapping("/{projectId}")
	public ResponseEntity<Project> getProjectById(@PathVariable Long projectId) {
	    return ResponseEntity.ok(projectService.getProjectById(projectId));
	}

	@PutMapping("/{projectId}")
	public ResponseEntity<Project> updateProject(@PathVariable Long projectId,@Valid @RequestBody Project project) {
	    Optional<Project> updated = projectService.updateProject(projectId, project);

	    if (updated.isPresent()) {
	        return ResponseEntity.ok(updated.get());
	    }

	    return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{projectId}")
	public ResponseEntity<Void> deleteProject(@PathVariable Long projectId) {

	    boolean deleted = projectService.deleteProject(projectId);

	    if (deleted) {
	        return ResponseEntity.noContent().build();
	    }

	    return ResponseEntity.notFound().build();
	}

	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable Long ownerId) {

	    return ResponseEntity.ok(
	            projectService.getProjectsByOwner(ownerId)
	    );
	}
	
	@GetMapping("/{projectId}/issues") 
	public ResponseEntity<List> getIssuesByProjectId( @PathVariable Long projectId) {

		return ResponseEntity.ok(
		        projectService.getIssuesByProjectId(projectId)
		);
	}

	@GetMapping("/projectName/{projectName}/issues") 
	public ResponseEntity<List> getIssuesByProjectName( @PathVariable String projectName) {
		return ResponseEntity.ok(
		        projectService.getIssuesByProjectName(projectName)
		);
	}
}
