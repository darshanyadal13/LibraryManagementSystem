package com.aj.lms.LibraryManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aj.lms.LibraryManagementSystem.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>
{

}
