package com.deloitte.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.Issue;

@FeignClient(name = "issue-service")
public interface IssueClient {
	
	@GetMapping("/api/issues/owner/{ownerId}")
	List<Issue> getIssuesByOwner(@PathVariable Long ownerId);

}
