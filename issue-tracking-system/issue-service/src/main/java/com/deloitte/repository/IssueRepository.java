package com.deloitte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Long>{
	List<Issue> findByProjectId(Long projectId);
	List<Issue> findByOwnerId(Long ownerId);
	List<Issue> findByAssigneeId(Long assignedId);
}
