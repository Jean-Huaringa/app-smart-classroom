package com.zisco.app.smart.classroom.mapper;

import com.zisco.app.smart.classroom.dto.request.UserRequest;
import com.zisco.app.smart.classroom.dto.response.UserResponse;
import com.zisco.app.smart.classroom.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
    UserResponse toResponse(User entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isDeleted", constant = "false")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    User toEntity(UserRequest dto);

    @Mapping(target = "id", ignore = true)            // no tocar ID
    @Mapping(target = "createdAt", ignore = true)     // no tocar fecha creación
    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "isDeleted", ignore = true)     // no cambiar
    @Mapping(target = "isEnabled", ignore = true)     // no cambiar
    void updateEntityFromRequest(
            UserRequest request,
            @MappingTarget User entity
    );
}
