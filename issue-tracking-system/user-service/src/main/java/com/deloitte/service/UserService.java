package com.deloitte.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.deloitte.client.IssueClient;
import com.deloitte.entity.User;
import com.deloitte.exception.ResourceNotFoundException;
import com.deloitte.repository.UserRepository;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final IssueClient issueClient;

	public UserService(UserRepository userRepository,IssueClient issueClient) {
	    this.userRepository = userRepository;
	    this.issueClient = issueClient;
	}

	public List<User> getAllUsers() {
	    return userRepository.findAll();
	}

	public User createUser(User user) {
	    return userRepository.save(user);
	}

	public User getUserById(Long userId) {
	    return userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User not found with id " + userId));
	}

	public Optional<User> login(String username, String password) {
	    return userRepository.findByUsernameAndPassword(username, password);
	}

	public Optional<User> getUserByUsername(String username) {
	    return userRepository.findByUsername(username);
	}
	
	public List getIssuesByUserId(Long userId){
		return issueClient.getIssuesByOwner(userId); 
	}

	public List getIssuesByUsername(String username) {
		Optional<User> user = userRepository.findByUsername(username);
		if (user.isPresent()){
			return issueClient.getIssuesByOwner(user.get().getUserId());
		}
		return List.of();
	}
}
