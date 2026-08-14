package com.deloitte.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/issues")
public class IssueController {
	
	private final IssueService issueService;

	public IssueController(IssueService issueService) {
	    this.issueService = issueService;
	}

	@GetMapping
	public ResponseEntity<List<Issue>> getAllIssues() {
	    return ResponseEntity.ok(issueService.getAllIssues());
	}

	@PostMapping
	public ResponseEntity<Issue> createIssue(@Valid @RequestBody Issue issue) {
	    return ResponseEntity.ok(issueService.createIssue(issue));
	}

	@GetMapping("/{id}")
	public ResponseEntity<Issue> getIssueById(@PathVariable Long id) {
		return ResponseEntity.ok(issueService.getIssueById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Issue> updateIssue(
	        @PathVariable Long id,
	        @Valid @RequestBody Issue issue) {

	    Optional<Issue> updated = issueService.updateIssue(id, issue);

	    if (updated.isPresent()) {
	        return ResponseEntity.ok(updated.get());
	    }

	    return ResponseEntity.notFound().build();
	}

	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<Issue>> getIssuesByProject(
	        @PathVariable Long projectId) {

	    return ResponseEntity.ok(
	            issueService.getIssuesByProject(projectId)
	    );
	}

	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<Issue>> getIssuesByOwner(
	        @PathVariable Long ownerId) {

	    return ResponseEntity.ok(
	            issueService.getIssuesByOwner(ownerId)
	    );
	}

	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<Issue>> getIssuesByAssignee(
	        @PathVariable Long assigneeId) {

	    return ResponseEntity.ok(
	            issueService.getIssuesByAssignee(assigneeId)
	    );
	}

}
