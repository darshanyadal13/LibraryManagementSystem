package com.aj.lms.LibraryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aj.lms.LibraryManagementSystem.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>
{

}
