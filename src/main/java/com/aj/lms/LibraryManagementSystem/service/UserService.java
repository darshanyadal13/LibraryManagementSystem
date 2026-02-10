package com.aj.lms.LibraryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.aj.lms.LibraryManagementSystem.dao.UserDao;
import com.aj.lms.LibraryManagementSystem.entity.Book;
import com.aj.lms.LibraryManagementSystem.entity.User;
import com.aj.lms.LibraryManagementSystem.repository.UserRepository;
import com.aj.lms.LibraryManagementSystem.util.ResponseStructure;

@Service
public class UserService {
	
	@Autowired
	private UserDao userDao;
	
	@Autowired
	private UserRepository userRepository;
	
	public ResponseEntity<ResponseStructure<User>> saveUser(User user) {
		userDao.saveUser(user);
		ResponseStructure<User> rs = new ResponseStructure<User>();
		rs.setData(user);
		rs.setMessege("User Saved");
		rs.setStatusCode(HttpStatus.CREATED.value());	
		return new ResponseEntity<ResponseStructure<User>>(rs, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<User>> findUserById(int id) {
		Optional<User> op = userDao.findUserById(id);
		
		 ResponseStructure<User> rs= new ResponseStructure<User>();
		 if(op.isPresent()) {
			 rs.setData(op.get());
			 rs.setMessege("User Fetched Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<User>>(rs, HttpStatus.CREATED);
		 }
		 else {
			 rs.setData(null);
			 rs.setMessege("User Not Found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<User>>(rs, HttpStatus.NOT_FOUND);
		 }
	}
	
	public ResponseEntity<ResponseStructure<List<User>>> findAllUser(){
		List<User> li = userDao.findAllUser();
		 
		 ResponseStructure<List<User>> rs = new ResponseStructure<List<User>>();
		 
		 if(!li.isEmpty())
		 {
			 rs.setData(li);
			 rs.setMessege("Users Fetched Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<List<User>>>(rs, HttpStatus.CREATED);
		 }
		 else
		 {
			 rs.setData(null);
			 rs.setMessege("Users Not found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<List<User>>>(rs, HttpStatus.NOT_FOUND);
		 }	 
	}
	
	public ResponseEntity<ResponseStructure<User>> deleteById(int id) {
		Optional<User> op = userDao.findUserById(id);
		
		 ResponseStructure<User> rs= new ResponseStructure<User>();
		 if(op.isPresent()) {
			 userDao.deleteById(id);
			 rs.setData(op.get());
			 rs.setMessege("User Deleted Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<User>>(rs, HttpStatus.CREATED);
		 }
		 else {
			 rs.setData(null);
			 rs.setMessege("User Not Found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<User>>(rs, HttpStatus.NOT_FOUND);
		 }
	}
	
	public ResponseEntity<ResponseStructure<User>> updateUser(User user, int id) {
		Optional<User> op = userDao.findUserById(id);
		
		ResponseStructure<User> rs= new ResponseStructure<User>();
		 if(op.isPresent()) {
			 userDao.updateUser(user, id);
			 rs.setData(op.get());
			 rs.setMessege("User Updated Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<User>>(rs, HttpStatus.CREATED);
		 }
		 else {
			 rs.setData(null);
			 rs.setMessege("User Not Found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<User>>(rs, HttpStatus.NOT_FOUND);
		 }
	}
	
}
