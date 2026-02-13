package com.kosal.java.learner.roomservice.exception;

public class NotExist extends RuntimeException{
	
	public NotExist(String id) {
		super("Room id :"+id+" , not exists in system" );
	}

}
