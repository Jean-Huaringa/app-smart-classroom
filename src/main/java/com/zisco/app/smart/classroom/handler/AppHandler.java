package com.zisco.app.smart.classroom.handler;

import com.zisco.app.smart.classroom.common.ApiResponse;
import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.AppRequest;
import com.zisco.app.smart.classroom.dto.response.AppResponse;
import com.zisco.app.smart.classroom.service.AppService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@AllArgsConstructor
public class AppHandler {

    private final AppService service;

    public Mono<ServerResponse> getByAll(ServerRequest request) {


        Long campusId = request.queryParam("campusId")
                .map(Long::valueOf)
                .orElse(null);

        String appName = request.queryParam("appName").orElse(null);
        String classCode = request.queryParam("classCode").orElse(null);


        return service.getByAll(campusId)
                .collectList()
                .flatMap(list -> {

                    ApiResponse<List<AppResponse>> apiResponse;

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

}
