package com.day1_springmvc_restbasic_todolist.mapper;

import com.day1_springmvc_restbasic_todolist.dto.TaskRequest;
import com.day1_springmvc_restbasic_todolist.dto.TaskResponse;
import com.day1_springmvc_restbasic_todolist.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    TaskMapper INSTANCE = Mappers.getMapper(TaskMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Task toEntity(TaskRequest taskRequest);

    TaskResponse toResponse(Task task);
}
