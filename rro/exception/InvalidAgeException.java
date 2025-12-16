package com.klu.rro.exception;

public class InvalidAgeException extends Exception {
   
	private static final long serialVersionUID = 1L;

	public InvalidAgeException(String message) {
        super(message);
    }
}