package com.zisco.app.smart.classroom.handler;

import com.zisco.app.smart.classroom.common.ApiResponse;
import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.ReservationRequest;
import com.zisco.app.smart.classroom.dto.response.ReservationResponse;
import com.zisco.app.smart.classroom.service.ReservationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

@Component
@AllArgsConstructor
public class ReservationHandler {

    private final ReservationService service;

    public Mono<ServerResponse> getByAllDay(ServerRequest request) {


        Long userId = request.queryParam("userId")
                .map(s -> {
                    try {
                        return Long.valueOf(s);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .orElse(null);


        Long statusId = request.queryParam("statusId")
                .map(s -> {
                    try {
                        return Long.valueOf(s);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .orElse(null);


        LocalDate day = request.queryParam("day")
                .map(LocalDate::parse)
                .orElse(null);


        return service.getByAllDay(
                        userId,
                        statusId,
                        day
                )
                .collectList()
                .flatMap(list -> {

                    ApiResponse<List<ReservationResponse>> apiResponse;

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

    public Mono<ServerResponse> getByAllDayFuture(ServerRequest request) {


        Long userId = request.queryParam("userId")
                .map(s -> {
                    try {
                        return Long.valueOf(s);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .orElse(null);


        Long statusId = request.queryParam("statusId")
                .map(s -> {
                    try {
                        return Long.valueOf(s);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .orElse(null);


        LocalDate day = request.queryParam("day")
                .map(LocalDate::parse)
                .orElse(null);


        return service.getByAllDayFuture(
                        userId,
                        statusId,
                        day
                )
                .collectList()
                .flatMap(list -> {

                    ApiResponse<List<ReservationResponse>> apiResponse;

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

    public Mono<ServerResponse> add(ServerRequest request) {
        return request.bodyToMono(ReservationRequest.class)
                .flatMap(service::add)
                .flatMap(saved ->
                        ServerResponse.ok()
                                .bodyValue(ApiResponse.success(
                                        "Business-Category mapping created successfully",
                                        saved
                                ))
                )
                .onErrorResume(e ->
                        ServerResponse.status(400)
                                .bodyValue(ApiResponse.error(e.getMessage()))
                );
    }

    public Mono<ServerResponse> updateStatusById(ServerRequest request) {

        Long id;

        try {
            id = Long.valueOf(request.pathVariable("id"));
        } catch (NumberFormatException e) {
            return ServerResponse.badRequest()
                    .bodyValue(ApiResponse.error("Invalid ID format"));
        }


        return service.updateStatusById(id, 2L)
                .flatMap(updated ->
                        ServerResponse.ok()
                                .bodyValue(ApiResponse.success(
                                        "Store status updated successfully",
                                        updated
                                ))
                )
                .onErrorResume(e ->
                        ServerResponse.status(404)
                                .bodyValue(ApiResponse.error(e.getMessage()))
                );
    }

}
