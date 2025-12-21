package com.zisco.app.smart.classroom.handler;

import com.zisco.app.smart.classroom.common.ApiResponse;
import com.zisco.app.smart.classroom.dto.response.ScheduleResponse;
import com.zisco.app.smart.classroom.service.ScheduleService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@AllArgsConstructor
public class ScheduleHandler {

    private final ScheduleService service;

    public Mono<ServerResponse> getByClassroomId(ServerRequest request) {

        Long classroomId = request.queryParam("classroomId")
                .map(s -> {
                    try {
                        return Long.valueOf(s);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .orElse(null);

        return service.getByClassroomId(
                        classroomId
                )
                .collectList()
                .flatMap(list -> {

                    ApiResponse<List<ScheduleResponse>> apiResponse;

                    if (list.isEmpty()) {
                        apiResponse = ApiResponse.success(
                                "No se encontraron tiendas habilitados",
                                list
                        );
                    } else {
                        apiResponse = ApiResponse.success(
                                "Lista de tiendas obtenida correctamente",
                                list
                        );
                    }

                    return ServerResponse.ok().bodyValue(apiResponse);
                });
    }


    public Mono<ServerResponse> getById(ServerRequest request) {

        Long id;

        try {
            id = Long.valueOf(request.pathVariable("id"));
        } catch (NumberFormatException e) {
            return ServerResponse.badRequest()
                    .bodyValue(ApiResponse.error("Invalid ID format"));
        }

        return service.getById(id)
                .flatMap(mapping ->
                        ServerResponse.ok()
                                .bodyValue(ApiResponse.success(mapping))
                )
                .onErrorResume(e ->
                        ServerResponse.status(404)
                                .bodyValue(ApiResponse.error("Business-Category mapping not found"))
                );
    }
}
