package com.aj.lms.LibraryManagementSystem.util;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseStructure<T>{
	private int statusCode;
	private String messege;
	private T data;
}
