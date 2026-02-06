package com.kosal.java.learner.roomservice.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.kosal.java.learner.roomservice.domain.Room;

public interface RoomRepository extends ReactiveMongoRepository<Room, String>{
	
	
	

	
}
