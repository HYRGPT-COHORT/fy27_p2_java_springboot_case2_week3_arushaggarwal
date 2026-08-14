package com.deloitte.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.entity.User;
import com.deloitte.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserService userService;

	public UserController(UserService userService) {
	    this.userService = userService;
	}

	@GetMapping
	public ResponseEntity<List<User>> getAllUsers() {
	    return ResponseEntity.ok(userService.getAllUsers());
	}

	@PostMapping
	public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
	    return ResponseEntity.ok(userService.createUser(user));
	}

	@PostMapping("/login")
	public ResponseEntity<User> login(@RequestBody User user) {

	    Optional<User> loggedInUser =
	            userService.login(user.getUsername(), user.getPassword());

	    if (loggedInUser.isPresent()) {
	        return ResponseEntity.ok(loggedInUser.get());
	    }

	    return ResponseEntity.notFound().build();
	}

	@GetMapping("/{userId}")
	public ResponseEntity<User> getUserById(@PathVariable Long userId) {
		return ResponseEntity.ok(userService.getUserById(userId));
	}
	
	@GetMapping("/{userId}/issues") 
	public ResponseEntity<List> getIssuesByUserId(@PathVariable Long userId) {
		return ResponseEntity.ok(userService.getIssuesByUserId(userId));
	}

	@GetMapping("/username/{username}/issues") 
	public ResponseEntity<List> getIssuesByUsername(@PathVariable String username) {
		return ResponseEntity.ok(userService.getIssuesByUsername(username));
	}

}
