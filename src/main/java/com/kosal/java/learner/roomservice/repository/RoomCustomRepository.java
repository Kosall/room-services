package com.kosal.java.learner.roomservice.repository;

import org.springframework.data.mongodb.core.query.Query;

import com.kosal.java.learner.roomservice.domain.Room;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface RoomCustomRepository {
	
	Flux<Room> findByFilter(Query query);
	
	Mono<Long> coundByFilter(Query query);

}
