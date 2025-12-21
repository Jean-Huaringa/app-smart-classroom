package com.zisco.app.smart.classroom.handler;

import com.zisco.app.smart.classroom.common.ApiResponse;
import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.ClassroomRequest;
import com.zisco.app.smart.classroom.dto.response.ClassroomResponse;
import com.zisco.app.smart.classroom.service.ClassroomService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

@Component
@AllArgsConstructor
public class ClassroomHandler {

    private final ClassroomService service;

    public Mono<ServerResponse> getByAll(ServerRequest request) {


        Long appId = request.queryParam("appId")
                .map(Long::valueOf)
                .orElse(null);

        Long campusId = request.queryParam("campusId")
                .map(Long::valueOf)
                .orElse(null);

        LocalDate day = request.queryParam("day")
                .map(LocalDate::parse)
                .orElse(null);



        return service.getByAll(
                        appId,
                        campusId,
                        day
                )
                .collectList()
                .flatMap(list -> {

                    ApiResponse<List<ClassroomResponse>> apiResponse;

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
