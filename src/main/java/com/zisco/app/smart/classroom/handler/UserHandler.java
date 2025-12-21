package com.zisco.app.smart.classroom.handler;

import com.zisco.app.smart.classroom.common.ApiResponse;
import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.UserRequest;
import com.zisco.app.smart.classroom.dto.response.UserResponse;
import com.zisco.app.smart.classroom.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@AllArgsConstructor
public class UserHandler {

    private final UserService service;

    public Mono<ServerResponse> getByPaginated(ServerRequest request) {

        Long statusId = request.queryParam("statusId")
                .map(s -> {
                    try {
                        return Long.valueOf(s);
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .orElse(null);

        String name = request.queryParam("name").orElse(null);
        String isEnabled = request.queryParam("isEnabled").orElse(null);

        Integer size = request.queryParam("size")
                .map(s -> {
                    try {
                        return Integer.valueOf(s);
                    } catch (NumberFormatException e) {
                        return 10;
                    }
                })
                .orElse(0);


        Integer page = request.queryParam("page")
                .map(p -> {
                    try {
                        return Integer.valueOf(p);
                    } catch (NumberFormatException e) {
                        return 0;
                    }
                })
                .orElse(0);

        return service.getByPaginated(
                        statusId,
                        name,
                        isEnabled,
                        size,
                        page
                )
                .flatMap(response -> {

                    ApiResponse<PaginatedResponse<UserResponse>> apiResponse;

                    if (response.getContent().isEmpty()) {
                        apiResponse = ApiResponse.success(
                                "No se encontraron tiendas para los filtros proporcionados",
                                response
                        );
                    } else {
                        apiResponse = ApiResponse.success(
                                "Lista paginada obtenida correctamente",
                                response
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


        String firebaseUid = request.queryParam("firebaseUid").orElse(null);

        return service.getById(id, firebaseUid)
                .flatMap(mapping ->
                        ServerResponse.ok()
                                .bodyValue(ApiResponse.success(mapping))
                )
                .onErrorResume(e ->
                        ServerResponse.status(404)
                                .bodyValue(ApiResponse.error("Business-Category mapping not found"))
                );
    }

    public Mono<ServerResponse> getByCodeAndPassword(ServerRequest request) {


        String code = request.queryParam("code").orElse(null);
        String password = request.queryParam("password").orElse(null);

        return service.getByCodeAndPassword(code, password)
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
        return request.bodyToMono(UserRequest.class)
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

    public Mono<ServerResponse> updateDisableById(ServerRequest request) {

        Long id;

        try {
            id = Long.valueOf(request.pathVariable("id"));
        } catch (NumberFormatException e) {
            return ServerResponse.badRequest()
                    .bodyValue(ApiResponse.error("Invalid ID format"));
        }

        String firebaseUid = request.queryParam("firebaseUid").orElse(null);

        return service.updateDisableById(id, firebaseUid)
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

    public Mono<ServerResponse> updateById(ServerRequest request) {

        return request.bodyToMono(UserRequest.class)
                .flatMap(body -> service.updateById(body))
                .flatMap(updated ->
                        ServerResponse.ok()
                                .bodyValue(ApiResponse.success(
                                        "Business updated successfully",
                                        updated
                                ))
                )
                .onErrorResume(e ->
                        ServerResponse.status(404)
                                .bodyValue(ApiResponse.error(e.getMessage()))
                );
    }

    public Mono<ServerResponse> deleteById(ServerRequest request) {
        Long id;

        try {
            id = Long.valueOf(request.pathVariable("id"));
        } catch (NumberFormatException e) {
            return ServerResponse.badRequest()
                    .bodyValue(ApiResponse.error("Invalid ID format"));
        }

        String firebaseUid = request.queryParam("firebaseUid").orElse(null);

        return service.deleteById(id, firebaseUid)
                .flatMap(result ->
                        ServerResponse.ok()
                                .bodyValue(ApiResponse.success("Store deleted successfully"))
                )
                .onErrorResume(e ->
                        ServerResponse.status(404)
                                .bodyValue(ApiResponse.error(e.getMessage()))
                );
    }


}
