package com.devsuperior.bds04.services.exceptions;

public class AccessDeniedException extends RuntimeException {
	public AccessDeniedException(String msg) {
		super(msg);
	}
}
