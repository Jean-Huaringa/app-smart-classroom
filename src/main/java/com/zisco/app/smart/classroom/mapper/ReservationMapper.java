package com.zisco.app.smart.classroom.mapper;

import com.zisco.app.smart.classroom.dto.request.ReservationRequest;
import com.zisco.app.smart.classroom.dto.response.ReservationResponse;
import com.zisco.app.smart.classroom.model.Reservation;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        builder = @Builder(disableBuilder = true),
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ReservationMapper {
    ReservationResponse toResponse(Reservation entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isDeleted", constant = "false")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    Reservation toEntity(ReservationRequest dto);

    @Mapping(target = "id", ignore = true)            // no tocar ID
    @Mapping(target = "createdAt", ignore = true)     // no tocar fecha creación
    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "isDeleted", ignore = true)     // no cambiar
    @Mapping(target = "isEnabled", ignore = true)     // no cambiar
    void updateEntityFromRequest(
            ReservationRequest request,
            @MappingTarget Reservation entity
    );
}
