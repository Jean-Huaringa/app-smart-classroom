package com.zisco.app.smart.classroom.router;

import com.zisco.app.smart.classroom.handler.ClassroomHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class ClassroomRouter {
    private static final String BASE_PATH = "/api/classroom";

    @Bean
    public RouterFunction<ServerResponse> classroomRoutes(ClassroomHandler handler) {
        return RouterFunctions.route()
                .path(BASE_PATH, builder -> builder
                        .GET("", handler::getByAll)
                        .GET("/{id}", handler::getById)
                ).build();
    }
}
