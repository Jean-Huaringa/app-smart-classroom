package com.zisco.app.smart.classroom.router;

import com.zisco.app.smart.classroom.handler.ReservationHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class ReservationRouter {
    private static final String BASE_PATH = "/api/reservation";

    @Bean
    public RouterFunction<ServerResponse> reservationRoutes(ReservationHandler handler) {
        return RouterFunctions.route()
                .path(BASE_PATH, builder -> builder
                        .GET("", handler::getByAllDay)
                        .GET("/future", handler::getByAllDayFuture)
                        .GET("/{id}", handler::getById)
                        .POST("", handler::add)
                        .PUT("/{id}", handler::updateStatusById)
                ).build();
    }
}
