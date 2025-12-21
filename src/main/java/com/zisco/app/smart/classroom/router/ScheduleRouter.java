package com.zisco.app.smart.classroom.router;

import com.zisco.app.smart.classroom.handler.ScheduleHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class ScheduleRouter {
    private static final String BASE_PATH = "/api/schedule";

    @Bean
    public RouterFunction<ServerResponse> scheduleRoutes(ScheduleHandler handler) {
        return RouterFunctions.route()
                .path(BASE_PATH, builder -> builder
                        .GET("", handler::getByClassroomId)
                        .GET("/{id}", handler::getById)
                ).build();
    }
}
