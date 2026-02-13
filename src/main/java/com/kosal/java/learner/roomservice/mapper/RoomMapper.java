package com.kosal.java.learner.roomservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.kosal.java.learner.roomservice.domain.Room;
import com.kosal.java.learner.roomservice.dto.RoomDTO;


@Mapper(componentModel = "spring")
public interface RoomMapper {
	@Mapping(target = "id", ignore = true)
	Room toRoom(RoomDTO roomDTO);
	
	RoomDTO toRoomDTO(Room room);
	
	@Mapping(target = "id", ignore = true)
	void updateRoomFromDTO(RoomDTO roomDTO, @MappingTarget Room entity);
	
}
