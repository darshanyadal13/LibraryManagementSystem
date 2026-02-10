package com.aj.lms.LibraryManagementSystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aj.lms.LibraryManagementSystem.dao.UserDao;
import com.aj.lms.LibraryManagementSystem.entity.User;
import com.aj.lms.LibraryManagementSystem.service.UserService;
import com.aj.lms.LibraryManagementSystem.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RequestMapping("/user")
@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Operation(description = "save User", summary = "to save User")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@PostMapping
	public ResponseEntity<ResponseStructure<User>> saveUser(@RequestBody User user) {
		return userService.saveUser(user);
	}
	
	@Operation(description = "Find User", summary = "to Find User By Id")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<User>>  findUserById(@PathVariable int id) {
		return userService.findUserById(id);
	}
	
	@Operation(description = "Find All User", summary = "to Find All User")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@GetMapping("/findalluser")
	public ResponseEntity<ResponseStructure<List<User>>>  findAllUser(){
		return userService.findAllUser();
	}
	
	@Operation(description = "Delete User", summary = "to Delete User")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<User>>  deleteById(@PathVariable int id) {
		return userService.deleteById(id);
	}
	
	@Operation(description = "Update Employee", summary = "to Update User")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<User>>  updateUser(@RequestBody User user,@PathVariable int id) {
		return userService.updateUser(user, id);
	}

}
