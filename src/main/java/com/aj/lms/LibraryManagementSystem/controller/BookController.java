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

import com.aj.lms.LibraryManagementSystem.entity.Book;
import com.aj.lms.LibraryManagementSystem.service.BookService;
import com.aj.lms.LibraryManagementSystem.util.ResponseStructure;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RequestMapping("/book")
@RestController
public class BookController {

	@Autowired
	private BookService bookService;
	
	@Operation(description = "save Book", summary = "to save Book")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>> saveBook(@RequestBody Book book) {
		return bookService.saveBook(book);
	}
	
	
	
	@Operation(description = "find Book", summary = "to Find Book By Id")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> findBookById(@PathVariable int id) {
		return bookService.findBookById(id);
	}
	
	
	
	@Operation(description = "Find all Book", summary = "to Find all Book")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@GetMapping("/findallbook")
	public ResponseEntity<ResponseStructure<List<Book>>> findAllBook(){
		return bookService.findAllBook();
	}
	
	
	
	@Operation(description = "Delete Book", summary = "to Delete Book")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> deleteById(@PathVariable int id) {
		return bookService.deleteById(id);
	}
	
	
	
	@Operation(description = "Update Book", summary = "to Update Book")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> updateBook(Book book, int id) {
		return bookService.updateBook(book, id);
	}
	
	
	
	@Operation(description = "Borrow Book", summary = "to Borrow Book")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@PutMapping("/borrowBook/{bookId}/{userId}")
	public ResponseEntity<ResponseStructure<Book>> borrowBook(@PathVariable int bookId,@PathVariable int userId)
	{
		return bookService.borrowBook(bookId, userId);
	}
	
	
	
	@Operation(description = "Return Book", summary = "to Return Book")
	@ApiResponses(value= {@ApiResponse(description = "Success", responseCode = "200"),@ApiResponse(description = "Failure", responseCode="400")})
	@PutMapping("/returnBook/{bookId}")
	public ResponseEntity<ResponseStructure<Book>> returnBook(@PathVariable int bookId){
		return bookService.returnBook(bookId);
	}
}
