package org.president.todoappsecurity.Mapper;

import org.mapstruct.Mapper;
import org.president.todoappsecurity.DTO.TaskDTO;
import org.president.todoappsecurity.DTO.TaskRequest;
import org.president.todoappsecurity.Entity.Task;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    TaskDTO toDTO(Task task);

    Task toEntity(TaskRequest taskDTO);

}
