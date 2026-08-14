package com.deloitte.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.deloitte.entity.Issue;
import com.deloitte.exception.ResourceNotFoundException;
import com.deloitte.repository.IssueRepository;

@Service
public class IssueService {
	
	private final IssueRepository issueRepository;

	public IssueService(IssueRepository issueRepository) {
	    this.issueRepository = issueRepository;
	}

	public List<Issue> getAllIssues() {
	    return issueRepository.findAll();
	}

	public Issue createIssue(Issue issue) {
	    return issueRepository.save(issue);
	}

	public Issue getIssueById(Long issueId) {
	    return issueRepository.findById(issueId).orElseThrow(()->new ResourceNotFoundException("Issue not found " + issueId));
	}

	public Optional<Issue> updateIssue(Long issueId, Issue issue) {

	    Optional<Issue> existing = issueRepository.findById(issueId);

	    if (existing.isPresent()) {
	        Issue i = existing.get();
	        i.setTitle(issue.getTitle());
	        i.setDescription(issue.getDescription());
	        i.setStatus(issue.getStatus());
	        i.setProjectId(issue.getProjectId());
	        i.setOwnerId(issue.getOwnerId());
	        i.setAssigneeId(issue.getAssigneeId());

	        return Optional.of(issueRepository.save(i));
	    }

	    return Optional.empty();
	}

	public List<Issue> getIssuesByProject(Long projectId) {
	    return issueRepository.findByProjectId(projectId);
	}

	public List<Issue> getIssuesByOwner(Long ownerId) {
	    return issueRepository.findByOwnerId(ownerId);
	}

	public List<Issue> getIssuesByAssignee(Long assigneeId) {
	    return issueRepository.findByAssigneeId(assigneeId);
	}

}
