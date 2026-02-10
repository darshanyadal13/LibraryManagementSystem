package com.aj.lms.LibraryManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.aj.lms.LibraryManagementSystem.dao.BookDao;
import com.aj.lms.LibraryManagementSystem.dao.UserDao;
import com.aj.lms.LibraryManagementSystem.entity.Book;
import com.aj.lms.LibraryManagementSystem.entity.User;
import com.aj.lms.LibraryManagementSystem.util.ResponseStructure;

@Service
public class BookService {

	@Autowired
	private BookDao bookDao;
	
	@Autowired
	private UserDao userDao;
	
	public ResponseEntity<ResponseStructure<Book>> saveBook(Book book) {
		bookDao.saveBook(book);
		ResponseStructure<Book> rs = new ResponseStructure<Book>();
		rs.setData(book);
		rs.setMessege("Book Saved");
		rs.setStatusCode(HttpStatus.CREATED.value());	
		return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Book>> findBookById(int id) {
		 Optional<Book> op = bookDao.findBookById(id);
		
		 ResponseStructure<Book> rs= new ResponseStructure<Book>();
		 if(op.isPresent()) {
			 rs.setData(op.get());
			 rs.setMessege("Book Fetched Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.CREATED);
		 }
		 else {
			 rs.setData(null);
			 rs.setMessege("Book Not Found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.NOT_FOUND);
		 }
	}
	
	public ResponseEntity<ResponseStructure<List<Book>>> findAllBook(){
		 List<Book> li = bookDao.findAllBook();
		 
		 ResponseStructure<List<Book>> rs = new ResponseStructure<List<Book>>();
		 
		 if(!li.isEmpty())
		 {
			 rs.setData(li);
			 rs.setMessege("Books Fetched Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<List<Book>>>(rs, HttpStatus.CREATED);
		 }
		 else
		 {
			 rs.setData(null);
			 rs.setMessege("Books Not found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<List<Book>>>(rs, HttpStatus.NOT_FOUND);
		 }	 
	}
	
	public ResponseEntity<ResponseStructure<Book>> deleteById(int id) {
		 Optional<Book> op = bookDao.findBookById(id);
			
		 ResponseStructure<Book> rs= new ResponseStructure<Book>();
		 if(op.isPresent()) {
			 bookDao.deleteById(id);
			 rs.setData(op.get());
			 rs.setMessege("Book Deleted Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.CREATED);
		 }
		 else {
			 rs.setData(null);
			 rs.setMessege("Book Not Found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.NOT_FOUND);
		 }
	}
	
	public ResponseEntity<ResponseStructure<Book>> updateBook(Book book, int id) {
		Optional<Book> op = bookDao.findBookById(id);
		
		ResponseStructure<Book> rs= new ResponseStructure<Book>();
		 if(op.isPresent()) {
			 bookDao.updateBook(book, id);
			 rs.setData(op.get());
			 rs.setMessege("Book Updated Successfully");
			 rs.setStatusCode(HttpStatus.CREATED.value());
			 
			 return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.CREATED);
		 }
		 else {
			 rs.setData(null);
			 rs.setMessege("Book Not Found");
			 rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			 
			 return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.NOT_FOUND);
		 }
	}
	
	public  ResponseEntity<ResponseStructure<Book>> borrowBook(int bookId, int userId){
		Book book = bookDao.findBookById(bookId).get();
		User user = userDao.findUserById(userId).get();
		
		ResponseStructure<Book> rs = new ResponseStructure<Book>();
		
		if(book !=null && user != null &&  !book.isBorrowed()) {
			bookDao.borrowBook(bookId, userId);

			rs.setData(book);
			rs.setMessege("Book Borrowed Successfully");
			rs.setStatusCode(HttpStatus.CREATED.value());
			
			return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.CREATED);
		}
		else {
			rs.setData(null);
			rs.setMessege("Book is not available");
			rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			
			return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.NOT_FOUND);
		}
	}
	
	public ResponseEntity<ResponseStructure<Book>> returnBook(int bookId){
		Book book = bookDao.findBookById(bookId).get();
		
		ResponseStructure<Book> rs = new ResponseStructure<Book>();
		
		if(book !=null) {
			bookDao.returnBook(bookId);
			rs.setData(book);
			rs.setMessege("Book returned Successfully");
			rs.setStatusCode(HttpStatus.CREATED.value());
			
			return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.CREATED);	
		}
		else {
			rs.setData(null);
			rs.setMessege("Book Not Returned");
			rs.setStatusCode(HttpStatus.NOT_FOUND.value());
			
			return new ResponseEntity<ResponseStructure<Book>>(rs, HttpStatus.NOT_FOUND);
		}
	}
}
