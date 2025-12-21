package com.zisco.app.smart.classroom.mapper;

import com.zisco.app.smart.classroom.dto.request.ClassroomRequest;
import com.zisco.app.smart.classroom.dto.response.ClassroomResponse;
import com.zisco.app.smart.classroom.model.Classroom;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ClassroomMapper {
    ClassroomResponse toResponse(Classroom entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isDeleted", constant = "false")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    Classroom toEntity(ClassroomRequest dto);

    @Mapping(target = "id", ignore = true)            // no tocar ID
    @Mapping(target = "createdAt", ignore = true)     // no tocar fecha creación
    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "isDeleted", ignore = true)     // no cambiar
    @Mapping(target = "isEnabled", ignore = true)     // no cambiar
    void updateEntityFromRequest(
            ClassroomRequest request,
            @MappingTarget Classroom entity
    );
}
