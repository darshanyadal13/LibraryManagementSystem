package com.aj.lms.LibraryManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.aj.lms.LibraryManagementSystem.entity.Book;
import com.aj.lms.LibraryManagementSystem.entity.User;
import com.aj.lms.LibraryManagementSystem.repository.BookRepository;
import com.aj.lms.LibraryManagementSystem.repository.UserRepository;

@Repository
public class BookDao {

	@Autowired
	private BookRepository repository;
	
	@Autowired
	private UserRepository userRepository;
	
	public Book saveBook(Book book) {
		return repository.save(book);
	}
	
	public Optional<Book> findBookById(int id) {
		return repository.findById(id);
	}
	
	public List<Book> findAllBook(){
		return repository.findAll();
	}
	
	public void deleteById(int id) {
		repository.deleteById(id);
	}
	
	public Book updateBook(Book book, int id) {
		Optional<Book> op = repository.findById(id);
		Book b = op.get();
		b.setAuthorName(book.getAuthorName());
		b.setBorrowed(book.isBorrowed());
		b.setName(book.getName());
		b.setBorrowedBy(book.getBorrowedBy());
		
		return repository.save(b);
	}
	
	public Book borrowBook(int bookId, int userId)
	{
		Book b = repository.findById(bookId).get();
		User user = userRepository.findById(userId).get();
		
		b.setBorrowed(true);
		b.setBorrowedBy(user);
		
		return repository.save(b);
		
	}
	
	public Book returnBook(int bookId) {
		Book b= repository.findById(bookId).get();
		
		b.setBorrowedBy(null);
		b.setBorrowed(false);
		
		return repository.save(b);
	}
	

}
