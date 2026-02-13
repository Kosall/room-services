package com.kosal.java.learner.roomservice.exception;

public class DeleteNotFound extends RuntimeException{
	public DeleteNotFound(String id) {
		super("Found no object with : "+id +" to delete");
	}

}
