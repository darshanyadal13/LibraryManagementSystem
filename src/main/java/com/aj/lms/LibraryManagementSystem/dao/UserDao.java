package com.aj.lms.LibraryManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.aj.lms.LibraryManagementSystem.entity.Book;
import com.aj.lms.LibraryManagementSystem.entity.User;
import com.aj.lms.LibraryManagementSystem.repository.UserRepository;

@Repository
public class UserDao {

	@Autowired
	private UserRepository repository;
	
	public User saveUser(User user) {
		return repository.save(user);
	}
	
	public Optional<User> findUserById(int id) {
		return repository.findById(id);
	}
	
	public List<User> findAllUser(){
		return repository.findAll();
	}
	
	public void deleteById(int id) {
		repository.deleteById(id);
	}
	
	public User updateUser(User user, int id) {
		Optional<User> op = repository.findById(id);
		User us = op.get();
		
		us.setName(user.getName());
		
		return repository.save(us);
	}
}
