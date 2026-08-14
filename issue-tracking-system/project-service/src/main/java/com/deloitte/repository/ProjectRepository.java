package com.deloitte.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
	
	Optional<Project> findByProjectName(String projectName);
	List<Project> findByOwnerId(Long ownerId);
}
