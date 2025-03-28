package com.user.exception;

public class EmptyException extends RuntimeException{
	private static final long serialVersionUID = 1L;

	public EmptyException() {
		super("Field cant be empty!!");
		// TODO Auto-generated constructor stub
	}

	public EmptyException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}
	
	
}
